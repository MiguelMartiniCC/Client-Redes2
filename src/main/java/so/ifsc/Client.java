package so.ifsc;

import com.google.gson.Gson;
import so.ifsc.Model.Message;
import so.ifsc.Threads.Rx;
import so.ifsc.View.Publish;
import so.ifsc.View.Subscribe;
import so.ifsc.View.Unsubscribe;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa a conexão do cliente com o broker.
 * Responsável por estabelecer a conexão TCP, enviar mensagens e
 * manter referências às views abertas para atualização de estado.
 */
public class Client {

    private static final Gson GSON = new Gson();

    // Compartilhado entre threads: última lista de tópicos recebida do broker
    public static List<String> latestTopics = new ArrayList<>();
    public static volatile boolean topicsUpdated = false;

    private final String host;
    private final int port;
    private final String clientId;
    private final String certPath;

    private Socket socket;
    private PrintWriter writer;

    private Publish publishView;
    private Subscribe subscribeView;
    private Unsubscribe unsubscribeView;

    public Client(String host, int port, String clientId, String certPath) {
        this.host = host;
        this.port = port;
        this.clientId = clientId;
        this.certPath = certPath;
    }

    /**
     * Abre a conexão TCP com o broker, envia CONNECT e inicia a thread de recepção.
     */
    public void connect() throws Exception {
        this.socket = new Socket(host, port);
        this.writer = new PrintWriter(this.socket.getOutputStream(), true);

        Message connectMsg = new Message();
        connectMsg.type = "CONNECT";
        connectMsg.clientId = clientId;
        send(connectMsg);

        new Thread(new Rx(this.socket.getInputStream(), this)).start();
    }

    /**
     * Lê os bytes do arquivo .crt e os converte para string hexadecimal,
     * pronto para ser enviado no campo {@code payload} do JSON.
     */
    public String loadCertificateAsHex() throws Exception {
        byte[] certBytes = Files.readAllBytes(Paths.get(certPath));
        StringBuilder hex = new StringBuilder();
        for (byte b : certBytes) {
            String h = Integer.toHexString(0xff & b);
            if (h.length() == 1) hex.append('0');
            hex.append(h);
        }
        return hex.toString();
    }

    public void send(Message msg) {
        writer.println(GSON.toJson(msg));
    }

    public void disconnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            System.err.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Getters e setters de views
    // -------------------------------------------------------------------------

    public String getClientId()   { return clientId; }
    public String getCertPath()   { return certPath; }
    public Socket getSocket()     { return socket; }

    public Publish getPublishView()                    { return publishView; }
    public void setPublishView(Publish publishView)    { this.publishView = publishView; }

    public Subscribe getSubscribeView()                    { return subscribeView; }
    public void setSubscribeView(Subscribe subscribeView)  { this.subscribeView = subscribeView; }

    public Unsubscribe getUnsubscribeView()                        { return unsubscribeView; }
    public void setUnsubscribeView(Unsubscribe unsubscribeView)    { this.unsubscribeView = unsubscribeView; }
}
