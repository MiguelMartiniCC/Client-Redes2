package so.ifsc.View;

import so.ifsc.Client;
import so.ifsc.Model.Message;

import javax.swing.SwingUtilities;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Tela de publicação: exibe o histórico de mensagens recebidas nos tópicos
 * inscritos e permite enviar novas mensagens.
 */
public class Publish extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Publish.class.getName());

    private final Client client;

    public Publish(Client client) {
        initComponents();
        this.client = client;

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                client.setPublishView(null);
            }
        });

        requestMyTopics();
        requestBuffer();
    }

    /** Adiciona uma mensagem recebida na área de texto. */
    public void addMessage(Message msg) {
        SwingUtilities.invokeLater(() ->
                jTextArea1.append("[" + msg.time + " - " + msg.topic + "] "
                        + msg.clientId + ": " + msg.payload + "\n")
        );
    }

    /** Atualiza o combo de tópicos disponíveis para publicação. */
    public void updateTopics(List<String> topics) {
        SwingUtilities.invokeLater(() -> {
            topic.removeAllItems();
            topics.forEach(topic::addItem);
        });
    }

    private void requestMyTopics() {
        Message msg = new Message();
        msg.type = "LIST_MY_TOPICS";
        msg.clientId = client.getClientId();
        client.send(msg);
    }

    private void requestBuffer() {
        Message msg = new Message();
        msg.type = "GET_BUFFER";
        msg.clientId = client.getClientId();
        client.send(msg);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        message = new javax.swing.JTextField();
        send = new javax.swing.JButton();
        topic = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel1.setText("Publish");

        send.setText("Enviar");
        send.addActionListener(this::sendActionPerformed);

        topic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        topic.addActionListener(this::topicActionPerformed);

        jLabel2.setText("Mensagem");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(168, 168, 168)
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(message, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(topic, 0, 141, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(send))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(message, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(topic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(send))
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sendActionPerformed
        if (topic.getSelectedItem() == null) return;

        String payload = message.getText().trim();
        if (payload.isEmpty()) return;

        Message msg = new Message();
        msg.type = "PUBLISH";
        msg.clientId = client.getClientId();
        msg.topic = topic.getSelectedItem().toString();
        msg.payload = payload;
        msg.date = LocalDate.now().toString();
        msg.time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        client.send(msg);
        message.setText("");
    }//GEN-LAST:event_sendActionPerformed

    private void topicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_topicActionPerformed
    }//GEN-LAST:event_topicActionPerformed

    public static void main(String[] args) {}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField message;
    private javax.swing.JButton send;
    private javax.swing.JComboBox<String> topic;
    // End of variables declaration//GEN-END:variables
}
