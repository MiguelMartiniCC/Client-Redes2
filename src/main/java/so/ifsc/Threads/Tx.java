package so.ifsc.Threads;

import com.google.gson.Gson;
import so.ifsc.Client;
import so.ifsc.Model.Message;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Thread de transmissão por linha de comando (modo texto, legado).
 * Mantida para compatibilidade; a interface gráfica usa {@link Client#send} diretamente.
 */
//public class Tx implements Runnable {
//
//    private static final Gson GSON = new Gson();
//
//    private final PrintWriter writer;
//    private final Scanner scanner;
//    private final String clientId;
//
//    public Tx(OutputStream out, String clientId) {
//        this.writer = new PrintWriter(out, true);
//        this.scanner = new Scanner(System.in);
//        this.clientId = clientId;
//    }
//
//    @Override
//    public void run() {
//        while (true) {
//            printMenu();
//            String choice = scanner.nextLine().trim();
//
//            switch (choice) {
//                case "1" -> handleSubscribe();
//                case "2" -> handlePublish();
//                case "3" -> handleUnsubscribe();
//                case "4" -> {
//                    send(buildMessage("DISCONNECT", null, null));
//                    writer.close();
//                    return;
//                }
//                default -> System.out.println("Opção inválida. Tente novamente.");
//            }
//        }
//    }
//
//    private void printMenu() {
//        System.out.println("\n=======================================================");
//        System.out.println("1. SUBSCRIBE   - Inscreva-se em um tópico");
//        System.out.println("2. PUBLISH     - Envie uma mensagem a um tópico");
//        System.out.println("3. UNSUBSCRIBE - Sair de um tópico");
//        System.out.println("4. DISCONNECT  - Sair da aplicação");
//        System.out.println("=======================================================");
//        System.out.print("> ");
//    }
//
//    private void handleSubscribe() {
//        List<String> topics = fetchAndWaitForTopics("LIST_ALL_TOPICS", "SUBSCRIBE");
//        if (topics == null) return;
//
//        String topic = selectOrCreateTopic(topics, "SUBSCRIBE");
//        if (topic == null) return;
//
//        send(buildMessage("SUBSCRIBE", topic, null));
//    }
//
//    private void handleUnsubscribe() {
//        List<String> topics = fetchAndWaitForTopics("LIST_MY_TOPICS", "UNSUBSCRIBE");
//        if (topics == null || topics.isEmpty()) return;
//
//        String topic = selectOrCreateTopic(topics, "UNSUBSCRIBE");
//        if (topic == null) return;
//
//        send(buildMessage("UNSUBSCRIBE", topic, null));
//        System.out.println("Saiu do tópico: " + topic);
//    }
//
//    private void handlePublish() {
//        // Publish é tratado pela interface gráfica; não há ação no modo texto.
//        System.out.println("Use a interface gráfica para publicar mensagens.");
//    }
//
//    private List<String> fetchAndWaitForTopics(String requestType, String action) {
//        send(buildMessage(requestType, null, null));
//        Client.topicsUpdated = false;
//        waitForTopicsUpdate();
//
//        List<String> topics = new ArrayList<>(Client.latestTopics);
//
//        if (topics.isEmpty()) {
//            if (action.equalsIgnoreCase("UNSUBSCRIBE")) {
//                System.out.println("Você não possui tópicos inscritos.");
//                return null;
//            }
//
//            System.out.print("Nenhum tópico disponível. Crie um novo: ");
//            String newTopic = scanner.nextLine().trim();
//            if (newTopic.isEmpty()) {
//                System.out.println("Nome do tópico não pode ser vazio.");
//                return null;
//            }
//            topics.add(newTopic);
//            Client.latestTopics.add(newTopic);
//        }
//
//        return topics;
//    }
//
//    private String selectOrCreateTopic(List<String> topics, String action) {
//        System.out.println("Tópicos disponíveis:");
//        for (int i = 0; i < topics.size(); i++) {
//            System.out.println(i + ". " + topics.get(i));
//        }
//        System.out.print("Selecione o índice ou -1 para criar novo: ");
//
//        int index = scanner.nextInt();
//        scanner.nextLine();
//
//        if (index == -1) {
//            System.out.print("Nome do novo tópico: ");
//            String newTopic = scanner.nextLine().trim();
//            if (newTopic.isEmpty()) {
//                System.out.println("Nome do tópico não pode ser vazio.");
//                return null;
//            }
//            return newTopic;
//        }
//
//        if (index >= 0 && index < topics.size()) {
//            return topics.get(index);
//        }
//
//        System.out.println("Índice inválido.");
//        return null;
//    }
//
//    private Message buildMessage(String type, String topic, String payload) {
//        Message msg = new Message();
//        msg.clientId = clientId;
//        msg.type = type;
//        msg.topic = topic;
//        msg.payload = payload;
//        msg.date = LocalDate.now().toString();
//        msg.time = LocalTime.now().toString();
//        return msg;
//    }
//
//    private void send(Message msg) {
//        writer.println(GSON.toJson(msg));
//    }
//
//    private void waitForTopicsUpdate() {
//        int attempts = 0;
//        while (!Client.topicsUpdated && attempts < 20) {
//            try {
//                Thread.sleep(100);
//            } catch (InterruptedException ignored) {
//                Thread.currentThread().interrupt();
//            }
//            attempts++;
//        }
//    }
//}
