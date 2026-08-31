package View.PDV;

import static Conexão.conexao.*;
import Classes.CtrlAcesso;
import Inicio.Tinicial;
import View.Operador.ViewOperador;
import java.awt.Color;
import java.awt.Font;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Vendas extends javax.swing.JFrame {

    DefaultTableModel model;

    Color fundoA = Color.YELLOW;
    Color fundoB = Color.WHITE;

    public JButton getBtnConsultar() {
        return btnConsultar;
    }

    public JButton getBtnExcluir() {
        return btnExcluir;
    }

    public JButton getBtnEditar() {
        return btnGrav;
    }



    public void limpar() {
        tfID.setText("");
        tfIDFun.setText("");
        tfDtV.setText("");
        tfCPF.setText("");
        tfPreco.setText("");
        tfQNTD.setText("");
        tfIDProd.setText("");
        tfIDV.setText("");
    }

    public void PsPor() {

        if (rbID.isSelected()) {
            tfID.setEditable(true);
            tfID.setBackground(fundoA);
            tfID.requestFocus();

            tfIDFun.setEditable(false);
            tfIDFun.setBackground(fundoB);

            tfDtV.setEditable(false);
            tfDtV.setBackground(fundoB);
        } else if (rbDtV.isSelected()) {
            tfID.setEditable(false);
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfIDFun.setEditable(false);
            tfIDFun.setBackground(fundoB);

            tfDtV.setEditable(true);
            tfDtV.setBackground(fundoA);
            tfDtV.requestFocus();

        } else if (rbIDFun.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfIDFun.setEditable(true);
            tfIDFun.setBackground(fundoA);
            tfIDFun.requestFocus();

            tfDtV.setEditable(false);
            tfDtV.setBackground(fundoB);
        }
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Vendas.class.getName());
    private static String Email;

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
    public Vendas(String Email) {
        initComponents();
        aplicarBorda(jPanel4, "Consultar por");
        Font fonteCabecalho = new Font("Century Gothic", Font.PLAIN, 12);
        Font fonteConteudo = new Font("Century Gothic", Font.PLAIN, 11);
        personalizarTabela(tbLista, null, fonteCabecalho, fonteConteudo);
        this.Email = Email;
        CtrlAcesso acesso = new CtrlAcesso();
        acesso.CtrlVendas(this, Email);

        //Altera modelo da tabela
        tbLista.getColumnModel().getColumn(0).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(1).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(2).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(3).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(4).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(5).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(6).setMaxWidth(100);
        tbLista.getColumnModel().getColumn(7).setMaxWidth(100);
        model = (DefaultTableModel) tbLista.getModel();
        tbLista.setVisible(false);
        
        setDefaultCloseOperation(ViewOperador.DO_NOTHING_ON_CLOSE);
        btnGrav.setEnabled(false);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbIDFun);
        Gbuttons.add(rbDtV);
        Gbuttons.clearSelection();

        tfID.setEditable(false);
        tfIDV.setEditable(false);
        tfIDProd.setEditable(false);
        tfIDFun.setEditable(false);
        tfPreco.setEditable(false);
        
        btnExcluir.setEnabled(false);
        btnEdit.setEnabled(false);
        btnConsultar.setEnabled(false);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tfIDFun = new javax.swing.JTextField();
        tfCPF = new javax.swing.JTextField();
        tfID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tfQNTD = new javax.swing.JTextField();
        tfPreco = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        tfIDV = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        tfIDProd = new javax.swing.JTextField();
        btnSrcF10 = new javax.swing.JButton();
        tfDtV = new javax.swing.JTextField();
        btnSrcF9 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        rbID = new javax.swing.JRadioButton();
        rbDtV = new javax.swing.JRadioButton();
        rbIDFun = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        btnGrav = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbLista = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        tfIDFun.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfCPF.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setText("ID:");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setText("ID do Funcionário:");

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("CPF:");

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Data da Venda:");

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalhes"));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel7.setText("Quantidade:");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel8.setText("Preço:");

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel5.setText("ID:");

        tfIDV.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel6.setText("ID do Produto:");

        tfIDProd.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        btnSrcF10.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnSrcF10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/lupa.png"))); // NOI18N
        btnSrcF10.setPreferredSize(new java.awt.Dimension(24, 24));
        btnSrcF10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSrcF10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 250, Short.MAX_VALUE)
                                .addComponent(tfPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(47, 47, 47))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(tfIDV, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(tfIDProd, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSrcF10, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tfIDV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(tfIDProd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSrcF10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(19, 19, 19))
        );

        tfDtV.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        btnSrcF9.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnSrcF9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/lupa.png"))); // NOI18N
        btnSrcF9.setPreferredSize(new java.awt.Dimension(24, 24));
        btnSrcF9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSrcF9ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(tfIDFun, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSrcF9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel3)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tfCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfDtV, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfDtV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfCPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfIDFun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSrcF9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(" Consultar por "));

        rbID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbID.setSelected(true);
        rbID.setText("ID da Venda");
        rbID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbIDActionPerformed(evt);
            }
        });

        rbDtV.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbDtV.setText("Data da Venda");
        rbDtV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbDtVActionPerformed(evt);
            }
        });

        rbIDFun.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbIDFun.setText("ID do Funcionário");
        rbIDFun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbIDFunActionPerformed(evt);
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
                    .addComponent(rbDtV)
                    .addComponent(rbIDFun))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rbID)
                .addGap(18, 18, 18)
                .addComponent(rbDtV)
                .addGap(18, 18, 18)
                .addComponent(rbIDFun)
                .addContainerGap(13, Short.MAX_VALUE))
        );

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

        btnGrav.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnGrav.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/gravar.png"))); // NOI18N
        btnGrav.setText("Gravar");
        btnGrav.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGrav.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGrav.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravActionPerformed(evt);
            }
        });

        btnExcluir.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/excluir1.png"))); // NOI18N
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

        btnEdit.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/editar2.png"))); // NOI18N
        btnEdit.setText("Editar");
        btnEdit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEdit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnConsultar, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                            .addComponent(btnExcluir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGrav, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
                            .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGrav, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        tbLista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Data Venda", "ID Func.", "CPF", "ID_Detalhes", "ID_Produto", "Preço", "QTDE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbIDActionPerformed

    private void rbDtVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbDtVActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbDtVActionPerformed

    private void rbIDFunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDFunActionPerformed
        PsPor();
        limpar();
        btnConsultar.setEnabled(true);
    }//GEN-LAST:event_rbIDFunActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String pesquisa = null, sql = "", table = "s", dtF;
        Date dt = null;
        if (rbID.isSelected()) {
            tbLista.setVisible(true);
            table = "s";
            pesquisa = tfID.getText();
            model.setRowCount(0);
            sql = "SELECT vendas.ID, vendas.Data_venda, vendas.ID_funcionario, vendas.CPF, "
                    + "detalhe_vendas.ID as ID_DV, detalhe_vendas.ID_Produto as ID_P,"
                    + " detalhe_vendas.Preco, detalhe_vendas.Quantidade "
                    + " from vendas JOIN detalhe_vendas ON detalhe_vendas.ID_venda = vendas.ID where vendas.ID = ? ";
        } else if (rbDtV.isSelected()) {
            table = "s";
            pesquisa = tfDtV.getText();
            
            sql = "SELECT vendas.ID, vendas.Data_venda, vendas.ID_funcionario, vendas.CPF, "
                    + "detalhe_vendas.ID as ID_DV, detalhe_vendas.ID_Produto as ID_P,"
                    + " detalhe_vendas.Preco, detalhe_vendas.Quantidade from vendas JOIN detalhe_vendas "
                    + "ON detalhe_vendas.ID_venda = vendas.ID  where vendas.Data_venda = STR_TO_DATE(?, '%d/%m/%Y') ";
        } else if (rbIDFun.isSelected()) {
            table = "s";
            pesquisa = tfIDFun.getText();

            sql = "SELECT vendas.ID, vendas.Data_venda, vendas.ID_funcionario, vendas.CPF, "
                    + "detalhe_vendas.ID as ID_DV, detalhe_vendas.ID_Produto as ID_P,"
                    + " detalhe_vendas.Preco, detalhe_vendas.Quantidade from vendas "
                    + "JOIN funcionarios ON funcionarios.ID = vendas.ID_funcionario "
                    + "JOIN detalhe_vendas ON detalhe_vendas.ID_venda = vendas.ID where vendas.ID_funcionario = ? ";
        }

        try {
            
            
            PreparedStatement stm = con.prepareStatement(sql,
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);
            stm.setString(1, pesquisa);

            ResultSet rs = stm.executeQuery();
            if (rs.first()) {
                btnExcluir.setEnabled(true);
                btnEdit.setEnabled(true);
                if (table.equals("s")) {
                    rs.previous();
                    tbLista.setVisible(true);
                    model.setRowCount(0);
                    while (rs.next()) {
                        String[] linha = new String[]{
                            rs.getString("ID"),
                            rs.getString("Data_venda"),
                            rs.getString("ID_Funcionario"),
                            rs.getString("CPF"),
                            rs.getString("ID_DV"),
                            rs.getString("ID_P"),
                            rs.getString("Quantidade"),
                            rs.getString("Preco"),};

                        model.addRow(linha);

                    }
           
                } else {
                    tfID.setText(rs.getString("ID"));
                    tfIDFun.setText(rs.getString("ID_Funcionario"));
                    tfCPF.setText(rs.getString("CPF"));
                    tfQNTD.setText(rs.getString("Quantidade"));
                    tfPreco.setText(rs.getString("Preco"));
                    DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate dtVF = LocalDate.parse(rs.getString("Data_venda"), formatoBanco);
                    tfDtV.setText(dtVF.format(formatoBR));
                    tfIDV.setText(rs.getString("ID_DV"));
                    tfIDProd.setText(rs.getString("ID_P"));
                }   
                    tfID.setBackground(fundoB);
                    tfIDFun.setBackground(fundoB);
                    tfDtV.setBackground(fundoB);
                    tfID.setEditable(true);
                    tfIDFun.setEditable(true);
                    tfDtV.setEditable(true);

                    ButtonGroup Gbuttons = new ButtonGroup();
                    Gbuttons.add(rbID);
                    Gbuttons.add(rbDtV);
                    Gbuttons.add(rbIDFun);
                    Gbuttons.clearSelection();
                

            } else {
                JOptionPane.showMessageDialog(null, "Dados não localizados!");
                if (rbID.isSelected()) {
                    tfID.setText("");
                    tfID.requestFocus();
                }
                if (rbDtV.isSelected()) {
                    tfDtV.setText("");
                    tfDtV.requestFocus();
                }
                if (rbIDFun.isSelected()) {
                    tfIDFun.setText("");
                    tfIDFun.requestFocus();
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
        model.setRowCount(0);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbDtV);
        Gbuttons.add(rbIDFun);
        Gbuttons.clearSelection();

        tfDtV.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfIDFun.setBackground(fundoB);
        model.setRowCount(0);

        tfIDFun.setEditable(false);
        tfID.setEditable(false);
        tfDtV.setEditable(true);
        tfIDV.setEditable(false);
        btnGrav.setEnabled(false);
        
        btnExcluir.setEnabled(false);
        btnEdit.setEnabled(false);
        btnConsultar.setEnabled(false);
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnGravActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravActionPerformed
        int resultDV, resultV, opcao;
        String sqlV, sqlDV;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Gravar as alterações?", "Alteração", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

        if (opcao == 0) {
            try {
                LocalDate dtVF = LocalDate.parse(tfDtV.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                
                sqlV = "UPDATE vendas SET "
                        + "Data_venda = ?, "
                        + "ID_Funcionario = ?, "
                        + "CPF = ? "
                        + "WHERE ID = ?";

                sqlDV = "UPDATE detalhe_vendas SET "
                        + "ID_produto = ?, "
                        + "ID_venda = ?, "
                        + "Quantidade = ?, "
                        + "preco = ? "
                        + "WHERE ID = ?";

                PreparedStatement stmDV = con.prepareStatement(sqlDV,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );
                stmDV.setString(1, tfIDProd.getText());
                stmDV.setString(2, tfID.getText());
                stmDV.setString(3, tfQNTD.getText());
                stmDV.setString(4, tfPreco.getText());
                stmDV.setString(5, tfIDV.getText());

                resultDV = stmDV.executeUpdate();

                PreparedStatement stmV = con.prepareStatement(sqlV,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );
                
                DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate dt = LocalDate.parse(tfDtV.getText(), formatoBR);
                String dataParaBanco = dt.format(formatoBanco);
                stmV.setString(1, dataParaBanco);
                stmV.setString(2, tfIDFun.getText());
                stmV.setString(3, tfCPF.getText());
                stmV.setString(4, tfID.getText());

                resultV = stmV.executeUpdate();

                if (resultV > 0 && resultDV > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Alterados com Sucesso!");
                    limpar();
                    btnGrav.setEnabled(false);
                    btnExcluir.setEnabled(false);
                    btnEdit.setEnabled(false);
                    btnConsultar.setEnabled(false);
                    tfIDFun.setEditable(false);
                    tfID.setEditable(false);
                    tfIDProd.setEditable(false);
                    tfIDV.setEditable(false);
                    tfPreco.setEditable(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao alterar!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }


    }//GEN-LAST:event_btnGravActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Confirma a exclusão?", "Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        if (opcao == 0) {
            ButtonGroup Gbuttons = new ButtonGroup();
            Gbuttons.add(rbID);
            Gbuttons.add(rbDtV);
            Gbuttons.add(rbIDFun);
            Gbuttons.clearSelection();
            tfIDFun.setBackground(fundoB);
            tfID.setBackground(fundoB);
            tfDtV.setBackground(fundoB);
            model.setRowCount(0);
            try {
                sql = "delete from vendas where id = ?";
                PreparedStatement stm = con.prepareStatement(sql,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );
                stm.setString(1, tfID.getText());
                result = stm.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Excluídos com Sucesso!");
                    limpar();
                    btnExcluir.setEnabled(false);
                    btnEdit.setEnabled(false);
                    btnConsultar.setEnabled(false);
                    tfIDFun.setEditable(false);
                    tfID.setEditable(false);
                    tfIDProd.setEditable(false);
                    tfIDV.setEditable(false);
                    tfPreco.setEditable(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao excluir!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        btnGrav.setEnabled(true);
        tfID.setEditable(false);
        tfIDV.setEditable(false);
        tfPreco.setEditable(true);
    }//GEN-LAST:event_btnEditActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new Tinicial(Email).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void tbListaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbListaMouseClicked
        int l;
        l = tbLista.getSelectedRow();

        tfID.setText((String) tbLista.getValueAt(l, 0));
        String dataTabela = (String) tbLista.getValueAt(l, 1);
        DateTimeFormatter formatoBanco = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dtVF = LocalDate.parse(dataTabela, formatoBanco);
        tfDtV.setText(dtVF.format(formatoBR));
        tfIDFun.setText((String) tbLista.getValueAt(l, 2));
        tfCPF.setText((String) tbLista.getValueAt(l, 3));
        tfIDV.setText((String) tbLista.getValueAt(l, 4));
        tfIDProd.setText((String) tbLista.getValueAt(l, 5));
        tfPreco.setText((String) tbLista.getValueAt(l, 6));
        tfQNTD.setText((String) tbLista.getValueAt(l, 7));


    }//GEN-LAST:event_tbListaMouseClicked

    private void btnSrcF9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSrcF9ActionPerformed
        try {
            String resultN, resultID;
            String sql = "select nome, ID from funcionarios";
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            ArrayList<String> lista = new ArrayList<>();

            while (rs.next()) {
                resultID = rs.getString("ID");
                resultN = rs.getString("Nome");
                lista.add(resultID + " - " + resultN);
            }

            String[] opcoes = lista.toArray(new String[0]);
            JComboBox<String> comboBox = new JComboBox<>(opcoes);

            // Mostrando o combo box dentro de um JOptionPane
            int resultado = JOptionPane.showConfirmDialog(
                null,
                comboBox,
                "Escolha uma opção",
                JOptionPane.OK_CANCEL_OPTION
            );

            // Verificando se o usuário clicou em OK
            if (resultado == JOptionPane.OK_OPTION) {
                String selecionado = (String) comboBox.getSelectedItem();
                String[] partes = selecionado.split(" - ");
                String nome = partes[1];
                String sqlSF = "select ID from funcionarios where Nome = ?";
                PreparedStatement stmSF = con.prepareStatement(sqlSF);
                stmSF.setString(1, nome);
                ResultSet rsSF = stmSF.executeQuery();

                if (rsSF.next()) {
                    tfIDFun.setText(rsSF.getString("ID"));
                }else{
                    System.out.println("erro");
                }
            } else {
                System.out.println("Cancelado");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnSrcF9ActionPerformed

    private void btnSrcF10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSrcF10ActionPerformed
        try {
            String resultN, resultID;
            String sql = "select nome, ID from produtos";
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            ArrayList<String> lista = new ArrayList<>();

            while (rs.next()) {
                resultID = rs.getString("ID");
                resultN = rs.getString("Nome");
                lista.add(resultID + " - " + resultN);
            }

            String[] opcoes = lista.toArray(new String[0]);
            JComboBox<String> comboBox = new JComboBox<>(opcoes);

            // Mostrando o combo box dentro de um JOptionPane
            int resultado = JOptionPane.showConfirmDialog(
                null,
                comboBox,
                "Escolha uma opção",
                JOptionPane.OK_CANCEL_OPTION
            );

            // Verificando se o usuário clicou em OK
            if (resultado == JOptionPane.OK_OPTION) {
                String selecionado = (String) comboBox.getSelectedItem();
                String[] partes = selecionado.split(" - ");
                String nome = partes[1];
                String sqlSF = "select ID from produtos where Nome = ?";
                PreparedStatement stmSF = con.prepareStatement(sqlSF);
                stmSF.setString(1, nome);
                ResultSet rsSF = stmSF.executeQuery();

                if (rsSF.next()) {
                    tfIDProd.setText(rsSF.getString("ID"));
                }else{
                    System.out.println("erro");
                }
            } else {
                System.out.println("Cancelado");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnSrcF10ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Vendas(Email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnGrav;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSrcF10;
    private javax.swing.JButton btnSrcF9;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbDtV;
    private javax.swing.JRadioButton rbID;
    private javax.swing.JRadioButton rbIDFun;
    private javax.swing.JTable tbLista;
    private javax.swing.JTextField tfCPF;
    private javax.swing.JTextField tfDtV;
    private javax.swing.JTextField tfID;
    private javax.swing.JTextField tfIDFun;
    private javax.swing.JTextField tfIDProd;
    private javax.swing.JTextField tfIDV;
    private javax.swing.JTextField tfPreco;
    private javax.swing.JTextField tfQNTD;
    // End of variables declaration//GEN-END:variables

    public Object btnExcluir() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Object btnConsultar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
