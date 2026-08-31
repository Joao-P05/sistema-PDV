package View.PDV;

import Classes.CtrlAcesso;
import static Conexão.conexao.con;
import Inicio.Tinicial;
import View.Operador.ViewOperador;
import java.awt.Color;
import java.awt.Font;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Funcionarios extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Funcionarios.class.getName());
    private static String Email;

    public JButton getBtnExcluir() {
        return btnExcluir;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    DefaultTableModel model;
    Color fundoA = Color.YELLOW;
    Color fundoB = Color.WHITE;

    public void PsPor() {

        if (rbID.isSelected()) {
            tfID.setEditable(true);
            tfID.setBackground(fundoA);
            tfID.requestFocus();

            tfNome.setEditable(false);
            tfNome.setBackground(fundoB);

            tfCargo.setEditable(false);
            tfCargo.setBackground(fundoB);
        } else if (rbCargo.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(false);
            tfNome.setBackground(fundoB);

            tfCargo.setEditable(true);
            tfCargo.setBackground(fundoA);
            tfCargo.requestFocus();

        } else if (rbNome.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(true);
            tfNome.setBackground(fundoA);
            tfNome.requestFocus();

            tfCargo.setEditable(false);
            tfCargo.setBackground(fundoB);
        }

    }

    public void limpar() {
        tfID.setText("");
        tfNome.setText("");
        tfCargo.setText("");
        tfCPF.setText("");
        tfDtNasc.setText("");
        tfRG.setText("");
        tfStatus.setText("");
        tfSenha.setText("");
        tfNivel.setText("");
        tfFone.setText("");
        tfEmail.setText("");
        tfSalario.setText("");
        tfEndereco.setText("");
        tfCity.setText("");
        tfCEP.setText("");

    }
    public void Campos(boolean stat){
        tfID.setEditable(stat);
        tfNome.setEditable(stat);
        tfCargo.setEditable(stat);
        tfCPF.setEditable(stat);
        tfDtNasc.setEditable(stat);
        tfRG.setEditable(stat);
        tfStatus.setEditable(stat);
        tfSenha.setEditable(stat);
        tfNivel.setEditable(stat);
        tfFone.setEditable(stat);
        tfEmail.setEditable(stat);
        tfSalario.setEditable(stat);
        tfEndereco.setEditable(stat);
        tfCity.setEditable(stat);
        tfCEP.setEditable(stat);

    }

    public void aplicarBorda(JPanel panel, String titulo) {
    TitledBorder borda = BorderFactory.createTitledBorder(
        BorderFactory.createEtchedBorder(), 
        titulo
    );
    borda.setTitleFont(new Font("Century Gothic", Font.PLAIN, 12));
    panel.setBorder(borda); 
    }

    public void personalizarTabela(JTable tabela, String[] colunas, Font fonteCabecalho, Font fonteConteudo) {
    if (tabela != null) {
  
        if (tabela.getTableHeader() != null) {
            tabela.getTableHeader().setFont(fonteCabecalho);
            tabela.getTableHeader().setBackground(Color.WHITE);
            tabela.getTableHeader().setForeground(Color.BLACK);
        }

        tabela.setFont(fonteConteudo);
        tabela.setRowHeight(25);
        tabela.setSelectionBackground(new Color(200, 200, 255));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabela.setDefaultRenderer(Object.class, centerRenderer);
    }
}
    public Funcionarios(String Email) {
        initComponents();
        aplicarBorda(jPanelConsulta, "Consultar por:");
        Font fonteCabecalho = new Font("Century Gothic", Font.PLAIN, 12);
        Font fonteConteudo = new Font("Century Gothic", Font.PLAIN, 11);
        personalizarTabela(tbLista, null, fonteCabecalho, fonteConteudo);
        
        this.Email = Email;
        CtrlAcesso acess = new CtrlAcesso();
        acess.CtrlFun(this, Email);

        tbLista.getColumnModel().getColumn(0).setMaxWidth(40);
        tbLista.getColumnModel().getColumn(1).setMaxWidth(120);
        tbLista.getColumnModel().getColumn(2).setMaxWidth(80);
        tbLista.getColumnModel().getColumn(3).setMaxWidth(110);
        tbLista.getColumnModel().getColumn(4).setMaxWidth(95);
        tbLista.getColumnModel().getColumn(5).setMaxWidth(90);
        tbLista.getColumnModel().getColumn(6).setMaxWidth(60);
        tbLista.getColumnModel().getColumn(7).setMaxWidth(90);
        tbLista.getColumnModel().getColumn(8).setMaxWidth(110);
        tbLista.getColumnModel().getColumn(9).setMaxWidth(190);
        tbLista.getColumnModel().getColumn(10).setMaxWidth(160);
        tbLista.getColumnModel().getColumn(11).setMaxWidth(80);
        tbLista.getColumnModel().getColumn(12).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(13).setMaxWidth(90);
        tbLista.getColumnModel().getColumn(14).setMaxWidth(60);
        
        setDefaultCloseOperation(ViewOperador.DO_NOTHING_ON_CLOSE);
        model = (DefaultTableModel) tbLista.getModel();
        tbLista.setVisible(false);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbCargo);
        Gbuttons.clearSelection();
        btnGravar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnEditar.setEnabled(false);
        btnConsultar.setEnabled(false);
        
        Campos(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tfNome = new javax.swing.JTextField();
        tfCPF = new javax.swing.JTextField();
        tfID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        tfDtNasc = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        tfRG = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tfSenha = new javax.swing.JTextField();
        tfNivel = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        tfFone = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        tfEmail = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        tfSalario = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        tfEndereco = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        tfCity = new javax.swing.JTextField();
        tfCEP = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        tfStatus = new javax.swing.JTextField();
        tfCargo = new javax.swing.JTextField();
        jPanelConsulta = new javax.swing.JPanel();
        rbID = new javax.swing.JRadioButton();
        rbNome = new javax.swing.JRadioButton();
        rbCargo = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        btnGravar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnInserir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbLista = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        tfNome.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfCPF.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Nome:");

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setText("ID:");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setText("Cargo:");

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("CPF:");

        tfDtNasc.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel5.setText("Data de nascimento:");

        tfRG.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel6.setText("RG:");

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel7.setText("Nivel");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel8.setText("Senha:");

        tfSenha.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfNivel.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel9.setText("Telefone:");

        tfFone.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel10.setText("E-mail:");

        tfEmail.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel11.setText("Salário:");

        tfSalario.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfSalario.setText("R$");

        jLabel12.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel12.setText("Endereço:");

        tfEndereco.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel13.setText("Cidade:");

        jLabel14.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel14.setText("CEP:");

        tfCity.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfCEP.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel15.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel15.setText("Status:");

        tfStatus.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfCargo.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(tfNome, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfCity, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(tfSalario, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tfCargo, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tfDtNasc, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tfSenha, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tfFone, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE))
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(tfEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(tfNivel, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(22, 22, 22))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfCPF, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfRG, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(jLabel12)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfCEP))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfCPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(5, 5, 5)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfDtNasc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfRG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfFone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jLabel15)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfNivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfCity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfCEP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 61, Short.MAX_VALUE))))
        );

        jPanelConsulta.setBorder(javax.swing.BorderFactory.createTitledBorder(" Consultar por "));

        rbID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbID.setSelected(true);
        rbID.setText("ID");
        rbID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbIDActionPerformed(evt);
            }
        });

        rbNome.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbNome.setText("Nome");
        rbNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbNomeActionPerformed(evt);
            }
        });

        rbCargo.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbCargo.setText("Cargo");
        rbCargo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbCargoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelConsultaLayout = new javax.swing.GroupLayout(jPanelConsulta);
        jPanelConsulta.setLayout(jPanelConsultaLayout);
        jPanelConsultaLayout.setHorizontalGroup(
            jPanelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelConsultaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbID)
                    .addComponent(rbNome)
                    .addComponent(rbCargo))
                .addContainerGap(82, Short.MAX_VALUE))
        );
        jPanelConsultaLayout.setVerticalGroup(
            jPanelConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelConsultaLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(rbID)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbCargo)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel5.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnConsultar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/consultar.png"))); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnConsultar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });

        btnGravar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnGravar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/gravar.png"))); // NOI18N
        btnGravar.setText("Gravar");
        btnGravar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGravar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });

        btnExcluir.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/Excluir.png"))); // NOI18N
        btnExcluir.setText("Excluir");
        btnExcluir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnExcluir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/limpar.png"))); // NOI18N
        jButton5.setText("Limpar");
        jButton5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton5.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        btnEditar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/editar.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnInserir.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/cadastro.png"))); // NOI18N
        btnInserir.setText("Cadastrar");
        btnInserir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnInserir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnInserir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnExcluir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnConsultar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnEditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnInserir, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGravar, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(3, 3, 3))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnConsultar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnInserir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnGravar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53))
        );

        tbLista.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tbLista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Cargo", "CPF", "DataN", "RG", "Status", "Senha", "Fone", "Email", "Ender", "Salário", "Cidade", "CEP", "Nível"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tbLista.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbListaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbLista);

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/sair.png"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanelConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 6, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanelConsulta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbIDActionPerformed

    private void rbNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbNomeActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbNomeActionPerformed

    private void rbCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbCargoActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbCargoActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String pesquisa = null, sql = "", table = "n";
        if (rbID.isSelected()) {
            table = "n";
            pesquisa = tfID.getText();
            sql = "SELECT * from Funcionarios where ID = ?";
        } else if (rbNome.isSelected()) {
            pesquisa = "%" + tfNome.getText() + "%";
            table = "s";
            sql = "SELECT * from Funcionarios where Nome LIKE ?";
        } else if (rbCargo.isSelected()) {
            table = "s";
            pesquisa = tfCargo.getText();
            sql = "SELECT * from Funcionarios where Cargo = ?";
        }
        try {
            PreparedStatement stm = con.prepareStatement(sql,
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);
            stm.setString(1, pesquisa);

            ResultSet rs = stm.executeQuery();
            if (rs.first()) {
                if (table.equals("s")) {
                    rs.previous();
                    btnExcluir.setEnabled(true);
                    btnEditar.setEnabled(true);
                    tbLista.setVisible(true);
                    model.setRowCount(0);
                    while (rs.next()) {
                        String[] linha = new String[]{
                            rs.getString("ID"),
                            rs.getString("Nome"),
                            rs.getString("Cargo"),
                            rs.getString("CPF"),
                            rs.getString("Data_Nasc"),
                            rs.getString("RG"),
                            rs.getString("Status"),
                            rs.getString("Senha"),
                            rs.getString("Telefone"),
                            rs.getString("Email"),
                            rs.getString("Endereco"),
                            rs.getString("Salario"),
                            rs.getString("Cidade"),
                            rs.getString("CEP"),
                            rs.getString("Nivel"),};

                        model.addRow(linha);
                    }
                    tfID.setBackground(fundoB);
                    tfCargo.setBackground(fundoB);
                    tfNome.setBackground(fundoB);
                    tfID.setText("");
                    tfCargo.setText("");
                    tfNome.setText("");

                    ButtonGroup Gbuttons = new ButtonGroup();
                    Gbuttons.add(rbID);
                    Gbuttons.add(rbNome);
                    Gbuttons.add(rbCargo);
                    Gbuttons.clearSelection();
                    
                    Campos(false);
                    
                } else {
                    btnExcluir.setEnabled(true);
                    btnEditar.setEnabled(true);
                    tfID.setText(rs.getString("ID"));
                    tfNome.setText(rs.getString("Nome"));
                    tfCargo.setText(rs.getString("Cargo"));
                    tfCPF.setText(rs.getString("CPF"));
                    DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate dtVF = LocalDate.parse(rs.getString("Data_Nasc"), formatoBanco);
                    tfDtNasc.setText(dtVF.format(formatoBR));
                    tfRG.setText(rs.getString("RG"));
                    tfSenha.setText(rs.getString("Senha"));
                    tfStatus.setText(rs.getString("Status"));
                    tfNivel.setText(rs.getString("Nivel"));
                    tfFone.setText(rs.getString("Telefone"));
                    tfEmail.setText(rs.getString("Email"));
                    tfSalario.setText(rs.getString("Salario"));
                    tfEndereco.setText(rs.getString("Endereco"));
                    tfCity.setText(rs.getString("Cidade"));
                    tfCEP.setText(rs.getString("CEP"));

                    tfID.setBackground(fundoB);
                    tfCargo.setBackground(fundoB);
                    tfNome.setBackground(fundoB);
                    tfID.setEditable(true);
                    tfCargo.setEditable(true);
                    tfNome.setEditable(true);
                    ButtonGroup Gbuttons = new ButtonGroup();
                    Gbuttons.add(rbID);
                    Gbuttons.add(rbNome);
                    Gbuttons.add(rbCargo);
                    Gbuttons.clearSelection();
                    
                    tfID.setEditable(false);
                    tfCargo.setEditable(true);
                }

            } else {
                JOptionPane.showMessageDialog(null, "Dados não localizados!");
                System.out.println("SQL: " + sql);
                if (rbID.isSelected()) {
                    tfID.setText("");
                    tfID.requestFocus();
                }
                if (rbNome.isSelected()) {
                    tfNome.setText("");
                    tfNome.requestFocus();
                }
                if (rbCargo.isSelected()) {
                    tfCargo.setText("");
                    tfCargo.requestFocus();
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnGravarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Gravar as alterações?", "Alteração", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

        if (opcao == 0) {
            try {
                sql = "UPDATE funcionarios SET "
                        + "Nome = ?, "
                        + "cargo = ?, CPF = ?, "
                        + "Data_Nasc = ?, RG = ?, "
                        + "Status = ?, Senha = ?, Telefone = ?, "
                        + "Email = ?, Endereco = ?, Salario = ?, Cidade = ?, CEP = ?, Nivel = ? "
                        + "WHERE id = ?";

                PreparedStatement stm = con.prepareStatement(sql,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                stm.setString(1, tfNome.getText());
                stm.setString(2, tfCargo.getText());
                stm.setString(3, tfCPF.getText());
                DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate dt = LocalDate.parse(tfDtNasc.getText(), formatoBR);
                String dataParaBanco = dt.format(formatoBanco);
                stm.setString(4, dataParaBanco);
                stm.setString(5, tfRG.getText());
                stm.setString(6, tfStatus.getText());
                stm.setString(7, tfSenha.getText());
                stm.setString(8, tfFone.getText());
                stm.setString(9, tfEmail.getText());
                stm.setString(10, tfEndereco.getText());
                stm.setString(11, tfSalario.getText());
                stm.setString(12, tfCity.getText());
                stm.setString(13, tfCEP.getText());
                stm.setString(14, tfNivel.getText());
                stm.setString(15, tfID.getText());

                result = stm.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Alterados com Sucesso!");
                    limpar();
                    btnGravar.setEnabled(false);
                    Campos(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao alterar!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }
    }//GEN-LAST:event_btnGravarActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        limpar();
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbCargo);
        Gbuttons.clearSelection();

        tfNome.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfCargo.setBackground(fundoB);
        model.setRowCount(0);
        
        btnGravar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnEditar.setEnabled(false);
        btnConsultar.setEnabled(false);
        
        Campos(false);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        btnGravar.setEnabled(true);
        tfID.setEditable(false);
        Campos(true);
    }//GEN-LAST:event_btnEditarActionPerformed

    private void tbListaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbListaMouseClicked
        int l = tbLista.getSelectedRow();

        tfID.setText((String) tbLista.getValueAt(l, 0));
        tfNome.setText((String) tbLista.getValueAt(l, 1));
        tfCargo.setText((String) tbLista.getValueAt(l, 2));
        tfCPF.setText((String) tbLista.getValueAt(l, 3));
        String dataTabela = (String) tbLista.getValueAt(l, 4);
        DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dtVF = LocalDate.parse(dataTabela, formatoBanco);
        tfDtNasc.setText(dtVF.format(formatoBR));
        tfRG.setText((String) tbLista.getValueAt(l, 5));
        tfStatus.setText((String) tbLista.getValueAt(l, 6));
        tfSenha.setText((String) tbLista.getValueAt(l, 7));
        tfFone.setText((String) tbLista.getValueAt(l, 8));
        tfEmail.setText((String) tbLista.getValueAt(l, 9));
        tfEndereco.setText((String) tbLista.getValueAt(l, 10));
        tfSalario.setText((String) tbLista.getValueAt(l, 11));
        tfCity.setText((String) tbLista.getValueAt(l, 12));
        tfCEP.setText((String) tbLista.getValueAt(l, 13));
        tfNivel.setText((String) tbLista.getValueAt(l, 14));

    }//GEN-LAST:event_tbListaMouseClicked

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Confirma a exclusão?", "Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbCargo);
        Gbuttons.clearSelection();
        tfNome.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfCargo.setBackground(fundoB);
        model.setRowCount(0);
        if (opcao == 0) {
            
            try {
                sql = "delete from funcionarios where id = ?";
                PreparedStatement stm = con.prepareStatement(sql,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );
                stm.setString(1, tfID.getText());
                result = stm.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Excluídos com Sucesso!");
                    limpar();
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao excluir!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed
        FuncInserir inserir = new FuncInserir();
        inserir.setVisible(true);
    }//GEN-LAST:event_btnInserirActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new Tinicial(Email).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Funcionarios(Email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanelConsulta;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbCargo;
    private javax.swing.JRadioButton rbID;
    private javax.swing.JRadioButton rbNome;
    private javax.swing.JTable tbLista;
    private javax.swing.JTextField tfCEP;
    private javax.swing.JTextField tfCPF;
    private javax.swing.JTextField tfCargo;
    private javax.swing.JTextField tfCity;
    private javax.swing.JTextField tfDtNasc;
    private javax.swing.JTextField tfEmail;
    private javax.swing.JTextField tfEndereco;
    private javax.swing.JTextField tfFone;
    private javax.swing.JTextField tfID;
    private javax.swing.JTextField tfNivel;
    private javax.swing.JTextField tfNome;
    private javax.swing.JTextField tfRG;
    private javax.swing.JTextField tfSalario;
    private javax.swing.JTextField tfSenha;
    private javax.swing.JTextField tfStatus;
    // End of variables declaration//GEN-END:variables
}
