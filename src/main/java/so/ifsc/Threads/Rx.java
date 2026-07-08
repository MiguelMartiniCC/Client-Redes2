package so.ifsc.Threads;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import so.ifsc.Client;
import so.ifsc.Model.Message;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Thread de recepção do cliente: lê mensagens do broker linha a linha,
 * desserializa o JSON e despacha para o handler correto.
 */
public class Rx implements Runnable {

    private static final Gson GSON = new Gson();

    private final BufferedReader reader;
    private final Client client;

    public Rx(InputStream in, Client client) {
        this.reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        this.client = client;
    }

    @Override
    public void run() {
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                Message msg = GSON.fromJson(line, Message.class);
                dispatch(msg);
            }
        } catch (IOException e) {
            System.err.println("Desconectado do broker: " + e.getMessage());
        }
    }

    private void dispatch(Message msg) {
        switch (msg.type.toUpperCase()) {
            case "MESSAGE"      -> handleIncomingMessage(msg);
            case "TOPICS_LIST"  -> handleTopicsList(msg);
            case "CHALLENGE"    -> handleChallenge();
            case "AUTH_SUCCESS" -> System.out.println("Autenticado com sucesso pelo broker.");
            case "AUTH_FAILED"  -> System.err.println("Autenticação recusada pelo broker.");
            default             -> System.err.println("Tipo de mensagem não reconhecido: " + msg.type);
        }
    }

    private void handleIncomingMessage(Message msg) {
        if (client.getPublishView() != null) {
            client.getPublishView().addMessage(msg);
        }
    }

    private void handleTopicsList(Message msg) {
        List<String> topics = GSON.fromJson(msg.payload, new TypeToken<List<String>>() {}.getType());

        Client.latestTopics = topics;
        Client.topicsUpdated = true;

        if (client.getPublishView() != null) {
            client.getPublishView().updateTopics(topics);
        }
        if (client.getSubscribeView() != null) {
            client.getSubscribeView().updateTopics(topics);
        }
        if (client.getUnsubscribeView() != null) {
            client.getUnsubscribeView().updateTopics(topics);
        }
    }

    private void handleChallenge() {
        try {
            String certHex = client.loadCertificateAsHex();

            Message authResponse = new Message();
            authResponse.type = "AUTH_RESPONSE";
            authResponse.clientId = client.getClientId();
            authResponse.payload = certHex;

            client.send(authResponse);
        } catch (Exception e) {
            System.err.println("Erro ao carregar certificado para autenticação: " + e.getMessage());
        }
    }
}
