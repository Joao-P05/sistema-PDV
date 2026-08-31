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

/**
 *
 * @author monte
 */
public class Fornecedores extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Fornecedores.class.getName());

    DefaultTableModel model;
    Color fundoA = Color.YELLOW;
    Color fundoB = Color.WHITE;

    public JButton getBtnExcluir() {
        return btnExcluir;
    }

    public JButton getBtnEditar() {
        return btnAlterar;
    }

    public JButton getBtnInserir() {
        return btnInserir;
    }

    public void PsPor() {

        if (rbID.isSelected()) {
            tfID.setEditable(true);
            tfID.setBackground(fundoA);
            tfID.requestFocus();

            tfNome.setEditable(false);
            tfNome.setBackground(fundoB);

            tfRSocial.setEditable(false);
            tfRSocial.setBackground(fundoB);
        } else if (rbRs.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(false);
            tfNome.setBackground(fundoB);

            tfRSocial.setEditable(true);
            tfRSocial.setBackground(fundoA);
            tfRSocial.requestFocus();

        } else if (rbNome.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(true);
            tfNome.setBackground(fundoA);
            tfNome.requestFocus();

            tfRSocial.setEditable(false);
            tfRSocial.setBackground(fundoB);
        }

    }

    public void limpar() {
        tfID.setText("");
        tfNome.setText("");
        tfRSocial.setText("");
        tfReprSocial.setText("");
        tfCNPJ.setText("");
        tfIE.setText("");
        tfTelefoneI.setText("");
        tfTelefoneII.setText("");
        tfEndereco.setText("");
        tfCidade.setText("");
        tfCEP.setText("");
        tfPais.setText("");
        tfStatus.setText("");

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
    private static String Email;

    public Fornecedores(String Email) {
        initComponents();
        aplicarBorda(jPanel4, "Consultar por");
        Font fonteCabecalho = new Font("Century Gothic", Font.PLAIN, 12);
        Font fonteConteudo = new Font("Century Gothic", Font.PLAIN, 11);
        personalizarTabela(tbLista, null, fonteCabecalho, fonteConteudo);
        
        this.Email = Email;
        CtrlAcesso acesso = new CtrlAcesso();
        acesso.CtrlForn(this, Email);

        tbLista.getColumnModel().getColumn(0).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(1).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(2).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(3).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(4).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(5).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(6).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(7).setMaxWidth(190);
        tbLista.getColumnModel().getColumn(8).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(9).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(10).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(11).setMaxWidth(100);
        
        setDefaultCloseOperation(ViewOperador.DO_NOTHING_ON_CLOSE);
        model = (DefaultTableModel) tbLista.getModel();
        tbLista.setVisible(false);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbRs);
        Gbuttons.clearSelection();
        btnEdit.setEnabled(false);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConsultar.setEnabled(false);
        tfID.setEditable(false);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tfNome = new javax.swing.JTextField();
        tfRSocial = new javax.swing.JTextField();
        tfReprSocial = new javax.swing.JTextField();
        tfID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        tfCNPJ = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        tfIE = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tfTelefoneI = new javax.swing.JTextField();
        tfTelefoneII = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        tfEndereco = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        tfCidade = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        tfCEP = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        tfPais = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        tfStatus = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        rbID = new javax.swing.JRadioButton();
        rbNome = new javax.swing.JRadioButton();
        rbRs = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        btnInserir = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbLista = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        tfNome.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfRSocial.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfReprSocial.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Nome:");

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setText("ID:");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setText("Razão social:");

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("Representante social:");

        tfCNPJ.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel5.setText("CNPJ:");

        tfIE.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel6.setText("Inscrição estadual(IE):");

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel7.setText("Telefone II:");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel8.setText("Telefone I:");

        tfTelefoneI.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfTelefoneII.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel9.setText("Endereço:");

        tfEndereco.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel10.setText("Cidade:");

        tfCidade.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel11.setText("CEP:");

        tfCEP.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCEP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfCEPActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel12.setText("País:");

        tfPais.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel13.setText("Status:");

        tfStatus.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tfRSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfNome, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(tfReprSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(tfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8)
                                    .addComponent(tfCNPJ, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfCEP, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tfIE, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(tfTelefoneII)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfCidade)
                                    .addComponent(tfPais))))
                        .addGap(22, 22, 22))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfTelefoneI, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(tfEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(jLabel13)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(tfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(tfNome, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfReprSocial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfRSocial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(5, 5, 5)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfCNPJ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfIE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfTelefoneI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfTelefoneII, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfCidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfCEP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfPais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(77, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, 480));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(" Consultar por "));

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

        rbRs.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbRs.setText("Razão Social");
        rbRs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbRsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbID)
                    .addComponent(rbNome)
                    .addComponent(rbRs))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addComponent(rbID)
                .addGap(18, 18, 18)
                .addComponent(rbNome)
                .addGap(18, 18, 18)
                .addComponent(rbRs)
                .addContainerGap())
        );

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 20, 130, -1));

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());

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

        btnInserir.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/cadastro.png"))); // NOI18N
        btnInserir.setText("Inserir");
        btnInserir.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnInserir.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnInserir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserirActionPerformed(evt);
            }
        });

        btnEdit.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/gravar.png"))); // NOI18N
        btnEdit.setText("Gravar");
        btnEdit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEdit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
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

        btnLimpar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/limpar.png"))); // NOI18N
        btnLimpar.setText("Limpar");
        btnLimpar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnLimpar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        btnAlterar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/editar.png"))); // NOI18N
        btnAlterar.setText("Editar");
        btnAlterar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnAlterar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnExcluir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConsultar, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE))
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                    .addComponent(btnInserir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAlterar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(btnInserir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAlterar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33))
        );

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 182, 239, 320));

        tbLista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Razão", "Repres", "CNPJ", "IE", "Fone I", "Fone II", "Ender", "Cidade", "CEP", "País", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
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
        if (tbLista.getColumnModel().getColumnCount() > 0) {
            tbLista.getColumnModel().getColumn(0).setResizable(false);
            tbLista.getColumnModel().getColumn(0).setPreferredWidth(50);
            tbLista.getColumnModel().getColumn(6).setMinWidth(100);
            tbLista.getColumnModel().getColumn(6).setPreferredWidth(100);
            tbLista.getColumnModel().getColumn(6).setMaxWidth(100);
            tbLista.getColumnModel().getColumn(7).setMinWidth(100);
            tbLista.getColumnModel().getColumn(7).setPreferredWidth(100);
            tbLista.getColumnModel().getColumn(7).setMaxWidth(100);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1, 520, 750, 310));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/sair.png"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 60, 140));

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

    private void rbRsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbRsActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbRsActionPerformed

    private void tfCEPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfCEPActionPerformed

    }//GEN-LAST:event_tfCEPActionPerformed

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed
        int result;
        String sql, Nome, RS, RepS, CNPJ, IE, telefoneI, telefoneII, endereco, cidade, CEP, pais, status;
        Nome = tfNome.getText();
        RS = tfRSocial.getText();
        RepS = tfReprSocial.getText();
        CNPJ = tfCNPJ.getText();
        IE = tfIE.getText();
        telefoneI = tfTelefoneI.getText();
        telefoneII = tfTelefoneII.getText();
        endereco = tfEndereco.getText();
        cidade = tfCidade.getText();
        CEP = tfCEP.getText();
        pais = tfPais.getText();
        status = tfStatus.getText();

        try {
            sql = "INSERT INTO Fornecedores(Nome, Razao_Social, "
                    + "Representante, CNPJ, I_E, Telefone1, Telefone2, Endereco, "
                    + "Cidade, CEP, Pais, Status) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Nome);
            stm.setString(2, RS);
            stm.setString(3, RepS);
            stm.setString(4, CNPJ);
            stm.setString(5, IE);
            stm.setString(6, telefoneI);
            stm.setString(7, telefoneII);
            stm.setString(8, endereco);
            stm.setString(9, cidade);
            stm.setString(10, CEP);
            stm.setString(11, pais);
            stm.setString(12, status);

            result = stm.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Dados Gravados com Sucesso!");
                limpar();
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao Gravar!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnInserirActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String pesquisa = null, sql = "", table = "n";
        if (rbID.isSelected()) {
            table = "n";
            pesquisa = tfID.getText();
            sql = "SELECT * from Fornecedores where ID = ?";
        } else if (rbNome.isSelected()) {
            pesquisa = "%" + tfNome.getText() + "%";
            table = "s";
            sql = "SELECT * from Fornecedores where Nome LIKE ?";
        } else if (rbRs.isSelected()) {
            table = "n";
            pesquisa = tfRSocial.getText();
            sql = "SELECT * from Fornecedores where Razao_social = ?";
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
                    model.setRowCount(0);
                    btnAlterar.setEnabled(true);
                    btnExcluir.setEnabled(true);
                    tbLista.setVisible(true);
                    while (rs.next()) {
                        String[] linha = new String[]{
                            rs.getString("ID"),
                            rs.getString("Nome"),
                            rs.getString("Razao_social"),
                            rs.getString("Representante"),
                            rs.getString("CNPJ"),
                            rs.getString("I_E"),
                            rs.getString("Telefone1"),
                            rs.getString("Telefone2"),
                            rs.getString("Endereco"),
                            rs.getString("Cidade"),
                            rs.getString("CEP"),
                            rs.getString("Pais"),
                            rs.getString("Status"),};
                        model.addRow(linha);
                    }
                    tfID.setBackground(fundoB);
                    tfRSocial.setBackground(fundoB);
                    tfNome.setBackground(fundoB);
                    tfID.setEditable(false);
                    tfRSocial.setEditable(true);
                    tfNome.setEditable(true);
                } else {
                    btnAlterar.setEnabled(true);
                    btnExcluir.setEnabled(true);
                    tfID.setText(rs.getString("ID"));
                    tfNome.setText(rs.getString("Nome"));
                    tfRSocial.setText(rs.getString("Razao_social"));
                    tfReprSocial.setText(rs.getString("Representante"));
                    tfCNPJ.setText(rs.getString("CNPJ"));
                    tfIE.setText(rs.getString("I_E"));
                    tfTelefoneI.setText(rs.getString("Telefone1"));
                    tfTelefoneII.setText(rs.getString("Telefone2"));
                    tfEndereco.setText(rs.getString("Endereco"));
                    tfCidade.setText(rs.getString("Cidade"));
                    tfCEP.setText(rs.getString("CEP"));
                    tfPais.setText(rs.getString("Pais"));
                    tfStatus.setText(rs.getString("Status"));

                    tfID.setBackground(fundoB);
                    tfRSocial.setBackground(fundoB);
                    tfNome.setBackground(fundoB);
                    tfID.setEditable(false);
                    tfRSocial.setEditable(true);
                    tfNome.setEditable(true);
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
                if (rbRs.isSelected()) {
                    tfRSocial.setText("");
                    tfRSocial.requestFocus();
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
        tfNome.requestFocus();

        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbRs);
        Gbuttons.clearSelection();

        tfNome.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfRSocial.setBackground(fundoB);
        model.setRowCount(0);

        tfRSocial.setEditable(true);
        tfID.setEditable(true);
        tfNome.setEditable(true);

        btnEdit.setEnabled(false);
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Gravar as alterações?", "Alteração", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

        if (opcao == 0) {
            try {
                sql = "UPDATE fornecedores SET "
                        + "Nome = ?, "
                        + "Razao_social = ?, Representante = ?, "
                        + "CNPJ = ?, I_E = ?, "
                        + "Telefone1 = ?, Telefone2 = ?, Endereco = ?, "
                        + "Cidade = ?, CEP = ?, Pais = ?, Status = ? "
                        + "WHERE id = ?";

                PreparedStatement stm = con.prepareStatement(sql,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                stm.setString(1, tfNome.getText());
                stm.setString(2, tfRSocial.getText());
                stm.setString(3, tfReprSocial.getText());
                stm.setString(4, tfCNPJ.getText());
                stm.setString(5, tfIE.getText());
                stm.setString(6, tfTelefoneI.getText());
                stm.setString(7, tfTelefoneII.getText());
                stm.setString(8, tfEndereco.getText());
                stm.setString(9, tfCidade.getText());
                stm.setString(10, tfCEP.getText());
                stm.setString(11, tfPais.getText());
                stm.setString(12, tfStatus.getText());
                stm.setString(13, tfID.getText());

                result = stm.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Alterados com Sucesso!");
                    limpar();
                    btnEdit.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao alterar!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        btnEdit.setEnabled(true);
        tfID.setEditable(false);
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void tbListaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbListaMouseClicked
        int l;
        l = tbLista.getSelectedRow();

        tfID.setText((String) tbLista.getValueAt(l, 0));
        tfNome.setText((String) tbLista.getValueAt(l, 1));
        tfRSocial.setText((String) tbLista.getValueAt(l, 2));
        tfReprSocial.setText((String) tbLista.getValueAt(l, 3));
        tfCNPJ.setText((String) tbLista.getValueAt(l, 4));
        tfIE.setText((String) tbLista.getValueAt(l, 5));
        tfTelefoneI.setText((String) tbLista.getValueAt(l, 6));
        tfTelefoneII.setText((String) tbLista.getValueAt(l, 7));
        tfEndereco.setText((String) tbLista.getValueAt(l, 8));
        tfCidade.setText((String) tbLista.getValueAt(l, 9));
        tfCEP.setText((String) tbLista.getValueAt(l, 10));
        tfPais.setText((String) tbLista.getValueAt(l, 11));
        tfStatus.setText((String) tbLista.getValueAt(l, 12));


    }//GEN-LAST:event_tbListaMouseClicked

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Confirma a exclusão?", "Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbNome);
        Gbuttons.add(rbRs);
        Gbuttons.clearSelection();
        tfNome.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfRSocial.setBackground(fundoB);
        model.setRowCount(0);
        if (opcao == 0) {
            try {
                sql = "delete from fornecedores where id = ?";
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

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new Tinicial(Email).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Fornecedores(Email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbID;
    private javax.swing.JRadioButton rbNome;
    private javax.swing.JRadioButton rbRs;
    private javax.swing.JTable tbLista;
    private javax.swing.JTextField tfCEP;
    private javax.swing.JTextField tfCNPJ;
    private javax.swing.JTextField tfCidade;
    private javax.swing.JTextField tfEndereco;
    private javax.swing.JTextField tfID;
    private javax.swing.JTextField tfIE;
    private javax.swing.JTextField tfNome;
    private javax.swing.JTextField tfPais;
    private javax.swing.JTextField tfRSocial;
    private javax.swing.JTextField tfReprSocial;
    private javax.swing.JTextField tfStatus;
    private javax.swing.JTextField tfTelefoneI;
    private javax.swing.JTextField tfTelefoneII;
    // End of variables declaration//GEN-END:variables
}
