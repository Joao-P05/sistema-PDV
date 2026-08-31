package View.Login;

import Classes.CtrlAcesso;
import static Classes.CtrlAcesso.Funcionarios;
import static Conexão.conexao.*;
import View.Operador.InicioOp;
import View.Operador.ViewOperador;
import Inicio.Tinicial;
import java.awt.Color;
import static java.awt.event.KeyEvent.VK_ENTER;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    public void limpar() {
        tfEmail.setText("");
        tfSenha.setText("");
        tfEmail.requestFocus();
    }

    public Login() {
        initComponents();
        conectar();
        Funcionarios();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel16 = new javax.swing.JPanel();
        tfEmail = new javax.swing.JTextField();
        tfSenha = new javax.swing.JTextField();
        labelEm = new javax.swing.JLabel();
        labelSh = new javax.swing.JLabel();
        btnEnter = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        labelEm1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel16.setBackground(new java.awt.Color(204, 204, 204));

        tfEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfEmailFocusGained(evt);
            }
        });
        tfEmail.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfEmailMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tfEmailMouseEntered(evt);
            }
        });
        tfEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfEmailActionPerformed(evt);
            }
        });
        tfEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfEmailKeyPressed(evt);
            }
        });

        tfSenha.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSenhaFocusGained(evt);
            }
        });
        tfSenha.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfSenhaMouseClicked(evt);
            }
        });
        tfSenha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfSenhaKeyPressed(evt);
            }
        });

        labelEm.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labelEm.setText("E-mail:");

        labelSh.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labelSh.setText("Senha:");

        btnEnter.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnEnter.setText("Entrar");
        btnEnter.setFocusPainted(false);
        btnEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnterActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 10)); // NOI18N
        jLabel3.setText("Criar conta");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });

        labelEm1.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        labelEm1.setText("Tela de Login");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelEm)
                            .addComponent(labelSh, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(btnEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(labelEm1)))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(labelEm1)
                .addGap(18, 18, 18)
                .addComponent(labelEm)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(labelSh)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(btnEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(84, Short.MAX_VALUE)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        CriarConta Criar = new CriarConta();
        Criar.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void btnEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnterActionPerformed
        btnEnter.setFocusPainted(false);
        btnEnter.setBackground(Color.WHITE);
        String sql, sqlC, Email, senha;
        Email = tfEmail.getText();
        senha = tfSenha.getText();

        if (!Email.equals("") && !senha.equals("")) {
            try {
                sql = "select Senha from funcionarios where Email = ?";
                PreparedStatement stm = con.prepareStatement(sql);
                stm.setString(1, Email);

                sqlC = "select Cargo from funcionarios where Email = ?";
                PreparedStatement stmC = con.prepareStatement(sqlC);
                stmC.setString(1, Email);

                ResultSet resultC = stmC.executeQuery();
                ResultSet result = stm.executeQuery();
                if (result.next() && resultC.next()) {
                    String Cargo = resultC.getString("Cargo");
                    String SenhaCr = result.getString("Senha");
                    if (senha.equals(SenhaCr)) {
                        String EmailLog = tfEmail.getText();
                        if(Cargo.equals("Operador")){
                            new InicioOp(EmailLog).setVisible(true);
                            this.dispose();
                        }else{
                            new Tinicial(EmailLog).setVisible(true);
                            this.dispose();
                        }

                    } else {
                        JOptionPane.showMessageDialog(null, "Senha incorreta, tente novamente.");
                        tfSenha.requestFocus();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Email não encontrado.");
                    tfEmail.requestFocus();
                }
            } catch (SQLException e) {
                System.out.print(e);
            }
        } else if (Email.equals("") && !senha.equals("")) {
            labelEm.setForeground(Color.RED);
            tfEmail.setForeground(Color.RED);
            tfEmail.setText("Preencha este campo!");
        } else if (senha.equals("") && !Email.equals("")) {
            labelSh.setForeground(Color.RED);
            tfSenha.setForeground(Color.RED);
            tfSenha.setText("Preencha este campo!");

        }

    }//GEN-LAST:event_btnEnterActionPerformed

    private void tfSenhaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSenhaKeyPressed
        if(evt.getKeyCode() == VK_ENTER){
            btnEnter.doClick();
        }
    }//GEN-LAST:event_tfSenhaKeyPressed

    private void tfSenhaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfSenhaMouseClicked
        labelSh.setForeground(Color.black);
        tfSenha.setForeground(Color.black);
        tfSenha.setText("");
    }//GEN-LAST:event_tfSenhaMouseClicked

    private void tfSenhaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSenhaFocusGained
        if (tfSenha.equals("")) {
            labelSh.setForeground(Color.black);
            tfSenha.setForeground(Color.black);
            tfSenha.setText("");
        } else {
        }

    }//GEN-LAST:event_tfSenhaFocusGained

    private void tfEmailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfEmailKeyPressed
        if(evt.getKeyCode() == VK_ENTER){
            tfSenha.requestFocus();
        }
    }//GEN-LAST:event_tfEmailKeyPressed

    private void tfEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfEmailActionPerformed

    }//GEN-LAST:event_tfEmailActionPerformed

    private void tfEmailMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfEmailMouseEntered

    }//GEN-LAST:event_tfEmailMouseEntered

    private void tfEmailMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfEmailMouseClicked
        labelEm.setForeground(Color.black);
        tfEmail.setForeground(Color.black);
        tfEmail.setText("");
    }//GEN-LAST:event_tfEmailMouseClicked

    private void tfEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfEmailFocusGained
        if (tfEmail.equals("")) {
            labelEm.setForeground(Color.black);
            tfEmail.setForeground(Color.black);
            tfEmail.setText("");
        } else {
        }
    }//GEN-LAST:event_tfEmailFocusGained

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEnter;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JLabel labelEm;
    private javax.swing.JLabel labelEm1;
    private javax.swing.JLabel labelSh;
    private javax.swing.JTextField tfEmail;
    private javax.swing.JTextField tfSenha;
    // End of variables declaration//GEN-END:variables
}
