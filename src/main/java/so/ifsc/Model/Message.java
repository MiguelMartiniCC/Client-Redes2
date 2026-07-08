package so.ifsc.Model;

/**
 * Representa uma mensagem trocada entre o cliente e o broker.
 * O campo {@code type} define o comando/evento (ex: CONNECT, PUBLISH, SUBSCRIBE).
 */
public class Message {
    public String type;
    public String clientId;
    public String topic;
    public String payload;
    public String date;
    public String time;
}
