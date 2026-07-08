package so.ifsc.View;

import so.ifsc.Client;
import so.ifsc.Model.Message;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Menu principal do cliente após autenticação bem-sucedida.
 */
public class Menu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Menu.class.getName());

    private final Client client;

    public Menu(Client client) {
        initComponents();
        this.client = client;
        clientName.setText(client.getClientId());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        subscribeBtn = new javax.swing.JButton();
        publishBtn = new javax.swing.JButton();
        unsubscribeBtn = new javax.swing.JButton();
        disconnectBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        topicBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        clientName = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        subscribeBtn.setText("Subscribe");
        subscribeBtn.addActionListener(this::subscribeBtnActionPerformed);

        publishBtn.setText("Publish");
        publishBtn.addActionListener(this::publishBtnActionPerformed);

        unsubscribeBtn.setText("Unsubscribe");
        unsubscribeBtn.addActionListener(this::unsubscribeBtnActionPerformed);

        disconnectBtn.setText("Disconnect");
        disconnectBtn.addActionListener(this::disconnectBtnActionPerformed);

        jLabel1.setText("Menu");

        topicBtn.setText("Topicos");
        topicBtn.addActionListener(this::topicBtnActionPerformed);

        jLabel2.setText("Cliente:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(182, 182, 182)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(topicBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(disconnectBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                                    .addComponent(publishBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(61, 61, 61)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(subscribeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(unsubscribeBtn)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(clientName)))
                .addContainerGap(78, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(publishBtn)
                    .addComponent(subscribeBtn))
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(disconnectBtn)
                    .addComponent(unsubscribeBtn))
                .addGap(30, 30, 30)
                .addComponent(topicBtn)
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(clientName))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void subscribeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_subscribeBtnActionPerformed
        Subscribe subscribe = new Subscribe(client);
        client.setSubscribeView(subscribe);
        subscribe.setVisible(true);
    }//GEN-LAST:event_subscribeBtnActionPerformed

    private void publishBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_publishBtnActionPerformed
        Publish publish = new Publish(client);
        client.setPublishView(publish);
        publish.setVisible(true);
    }//GEN-LAST:event_publishBtnActionPerformed

    private void topicBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_topicBtnActionPerformed
        String topicName = JOptionPane.showInputDialog(
                this,
                "Digite o nome do novo tópico:",
                "Criar Novo Tópico",
                JOptionPane.QUESTION_MESSAGE
        );

        if (topicName == null || topicName.trim().isEmpty()) return;

        topicName = topicName.trim();

        Message msg = new Message();
        msg.type = "SUBSCRIBE";
        msg.clientId = client.getClientId();
        msg.topic = topicName;
        msg.date = LocalDate.now().toString();
        msg.time = LocalTime.now().toString();

        client.send(msg);

        JOptionPane.showMessageDialog(this,
                "Tópico '" + topicName + "' criado e inscrito com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_topicBtnActionPerformed

    private void disconnectBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_disconnectBtnActionPerformed
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente se desconectar?",
                "Confirmar Saída",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Message msg = new Message();
            msg.type = "EXIT";
            msg.clientId = client.getClientId();
            msg.date = LocalDate.now().toString();
            msg.time = LocalTime.now().toString();

            client.send(msg);
            client.disconnect();

            JOptionPane.showMessageDialog(this, "Conexão encerrada.", "Até logo", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);

        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Erro ao desconectar", ex);
            System.exit(1);
        }
    }//GEN-LAST:event_disconnectBtnActionPerformed

    private void unsubscribeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unsubscribeBtnActionPerformed
        Unsubscribe unsubscribe = new Unsubscribe(client);
        client.setUnsubscribeView(unsubscribe);
        unsubscribe.setVisible(true);
    }//GEN-LAST:event_unsubscribeBtnActionPerformed

    public static void main(String[] args) {}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel clientName;
    private javax.swing.JButton disconnectBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton publishBtn;
    private javax.swing.JButton subscribeBtn;
    private javax.swing.JButton topicBtn;
    private javax.swing.JButton unsubscribeBtn;
    // End of variables declaration//GEN-END:variables
}
