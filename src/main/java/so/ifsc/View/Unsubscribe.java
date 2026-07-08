package so.ifsc.View;

import so.ifsc.Client;
import so.ifsc.Model.Message;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.List;

/**
 * Tela para cancelar a inscrição em um tópico.
 */
public class Unsubscribe extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Unsubscribe.class.getName());

    private final Client client;

    public Unsubscribe(Client client) {
        initComponents();
        this.client = client;

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                client.setUnsubscribeView(null);
            }
        });

        requestMyTopics();
    }

    /** Atualiza o combo com os tópicos nos quais o cliente está inscrito. */
    public void updateTopics(List<String> topicsList) {
        SwingUtilities.invokeLater(() -> {
            topic.removeAllItems();
            if (topicsList == null || topicsList.isEmpty()) {
                topic.addItem("Nenhum tópico inscrito");
                unsubscribeBtn.setEnabled(false);
                return;
            }
            unsubscribeBtn.setEnabled(true);
            topicsList.forEach(topic::addItem);
        });
    }

    private void requestMyTopics() {
        Message msg = new Message();
        msg.type = "LIST_MY_TOPICS";
        msg.clientId = client.getClientId();
        client.send(msg);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topic = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        unsubscribeBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        topic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        topic.addActionListener(this::topicActionPerformed);

        jLabel1.setText("Tópicos inscritos: ");

        unsubscribeBtn.setText("Unsubscribe");
        unsubscribeBtn.addActionListener(this::unsubscribeBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(topic, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(unsubscribeBtn)))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(topic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
                .addComponent(unsubscribeBtn)
                .addGap(68, 68, 68))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void topicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_topicActionPerformed
    }//GEN-LAST:event_topicActionPerformed

    private void unsubscribeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unsubscribeBtnActionPerformed
        String selectedTopic = topic.getSelectedItem() != null ? topic.getSelectedItem().toString() : "";

        if (selectedTopic.isEmpty()
                || selectedTopic.equals("Carregando seus tópicos...")
                || selectedTopic.equals("Nenhum tópico inscrito")) {
            JOptionPane.showMessageDialog(this, "Selecione um tópico válido.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Message msg = new Message();
        msg.type = "UNSUBSCRIBE";
        msg.clientId = client.getClientId();
        msg.topic = selectedTopic;
        msg.date = java.time.LocalDate.now().toString();
        msg.time = java.time.LocalTime.now().toString();

        client.send(msg);

        JOptionPane.showMessageDialog(this, "Você saiu do tópico: " + selectedTopic, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        client.setUnsubscribeView(null);
        dispose();
    }//GEN-LAST:event_unsubscribeBtnActionPerformed

    public static void main(String[] args) {}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JComboBox<String> topic;
    private javax.swing.JButton unsubscribeBtn;
    // End of variables declaration//GEN-END:variables
}
