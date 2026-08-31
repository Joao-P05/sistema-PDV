package View.Operador;

import View.Operador.ViewOperador;
import Classes.InsertOperador;
import static Classes.InsertOperador.Altv;
import static Conexão.conexao.con;
import static Conexão.conexao.desconectar;
import View.Login.Login;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import static java.awt.event.KeyEvent.VK_ENTER;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class InicioOp extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InicioOp.class.getName());
    private static String email;
    DefaultTableModel model;

    Color fundoA = Color.YELLOW;
    Color fundoB = Color.WHITE;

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
            btnRVend.setEnabled(true);

            tfID.setEditable(true);
            tfID.setBackground(fundoA);
            tfID.requestFocus();

            tfIDFun.setEditable(false);
            tfIDFun.setBackground(fundoB);

            tfDtV.setEditable(false);
            tfDtV.setBackground(fundoB);
        } else if (rbDtV.isSelected()) {
            btnRVend.setEnabled(true);

            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfIDFun.setEditable(false);
            tfIDFun.setBackground(fundoB);

            tfDtV.setEditable(true);
            tfDtV.setBackground(fundoA);
            tfDtV.requestFocus();
        } else if (rbIDFun.isSelected()) {
            btnRVend.setEnabled(true);

            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfIDFun.setEditable(true);
            tfIDFun.setBackground(fundoA);
            tfIDFun.requestFocus();

            tfDtV.setEditable(false);
            tfDtV.setBackground(fundoB);

        }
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
    
    public InicioOp(String Email) {
        this.email = Email;
        initComponents();
        aplicarBorda(jPanelConsultar, "Consultar por");
        aplicarBorda(jPanelDet, "Detalhes");
        aplicarBorda(jPanelDados, "Dados Consulta:");
        Font fonteCabecalho = new Font("Century Gothic", Font.PLAIN, 12);
        Font fonteConteudo = new Font("Century Gothic", Font.PLAIN, 11);
        personalizarTabela(tbLista, null, fonteCabecalho, fonteConteudo);
    
        btnRVend.setEnabled(false);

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
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbIDFun);
        Gbuttons.add(rbDtV);
        Gbuttons.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        btnNVenda = new javax.swing.JButton();
        btnRVend = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbLista = new javax.swing.JTable();
        jPanelConsultar = new javax.swing.JPanel();
        rbID = new javax.swing.JRadioButton();
        rbDtV = new javax.swing.JRadioButton();
        rbIDFun = new javax.swing.JRadioButton();
        jPanelDados = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        tfID = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        tfIDFun = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        tfDtV = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        tfCPF = new javax.swing.JTextField();
        jPanelDet = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tfQNTD = new javax.swing.JTextField();
        tfPreco = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        tfIDV = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        tfIDProd = new javax.swing.JTextField();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        btnNVenda.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnNVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/produto_1.png"))); // NOI18N
        btnNVenda.setText("Nova Venda");
        btnNVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNVendaActionPerformed(evt);
            }
        });

        btnRVend.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnRVend.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/vendas.png"))); // NOI18N
        btnRVend.setText("Relatório de Vendas");
        btnRVend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRVendActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/data-cleaning (1).png"))); // NOI18N
        jButton1.setText("Limpar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/logout.png"))); // NOI18N
        jButton4.setText("Log Out");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/switch.png"))); // NOI18N
        jButton5.setText("Encerrar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnRVend, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNVenda, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(btnRVend, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnNVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 148, Short.MAX_VALUE)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(113, 113, 113))
        );

        tbLista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "IDFuncio", "IDDetalhes", "IDProd", "Data", "CPF", "Qntd", "Preço"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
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
        jScrollPane2.setViewportView(tbLista);

        jPanelConsultar.setBorder(javax.swing.BorderFactory.createTitledBorder(" Consultar por "));

        rbID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbID.setText("ID");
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

        javax.swing.GroupLayout jPanelConsultarLayout = new javax.swing.GroupLayout(jPanelConsultar);
        jPanelConsultar.setLayout(jPanelConsultarLayout);
        jPanelConsultarLayout.setHorizontalGroup(
            jPanelConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelConsultarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbDtV)
                    .addComponent(rbID, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbIDFun))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelConsultarLayout.setVerticalGroup(
            jPanelConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelConsultarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(rbID)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbDtV)
                .addGap(12, 12, 12)
                .addComponent(rbIDFun, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelDados.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados Consulta"));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setText("ID:");

        tfID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfIDKeyPressed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setText("ID do Funcionário:");

        tfIDFun.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Data da Venda:");

        tfDtV.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("CPF:");

        tfCPF.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanelDadosLayout = new javax.swing.GroupLayout(jPanelDados);
        jPanelDados.setLayout(jPanelDadosLayout);
        jPanelDadosLayout.setHorizontalGroup(
            jPanelDadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDadosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelDadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(tfDtV, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfCPF)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(tfIDFun)
                    .addComponent(tfID))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanelDadosLayout.setVerticalGroup(
            jPanelDadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDadosLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfIDFun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfDtV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfCPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelDet.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalhes"));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel7.setText("Quantidade:");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel8.setText("Preço:");

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel5.setText("ID:");

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel6.setText("ID do produto:");

        javax.swing.GroupLayout jPanelDetLayout = new javax.swing.GroupLayout(jPanelDet);
        jPanelDet.setLayout(jPanelDetLayout);
        jPanelDetLayout.setHorizontalGroup(
            jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDetLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDetLayout.createSequentialGroup()
                        .addGroup(jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                            .addComponent(tfIDV, javax.swing.GroupLayout.Alignment.LEADING))
                        .addContainerGap(30, Short.MAX_VALUE))
                    .addGroup(jPanelDetLayout.createSequentialGroup()
                        .addGroup(jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addGroup(jPanelDetLayout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(tfIDProd, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanelDetLayout.setVerticalGroup(
            jPanelDetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDetLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfIDV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfIDProd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanelDados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(jPanelDet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jPanelConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanelDet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelDados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelConsultar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(32, 32, 32)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanelConsultar.getAccessibleContext().setAccessibleName("");
        jPanelConsultar.getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDActionPerformed
        limpar();
        PsPor();
    }//GEN-LAST:event_rbIDActionPerformed

    private void rbDtVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbDtVActionPerformed
        limpar();
        PsPor();
    }//GEN-LAST:event_rbDtVActionPerformed

    private void rbIDFunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDFunActionPerformed
        limpar();
        PsPor();
    }//GEN-LAST:event_rbIDFunActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        limpar();
        btnRVend.setEnabled(false);
        model.setRowCount(0);
        ButtonGroup Gbuttons = new ButtonGroup();
        Gbuttons.add(rbID);
        Gbuttons.add(rbDtV);
        Gbuttons.add(rbIDFun);
        Gbuttons.clearSelection();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnRVendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRVendActionPerformed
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
            model.setRowCount(0);
            sql = "SELECT vendas.ID, vendas.Data_venda, vendas.ID_funcionario, vendas.CPF, "
                    + "detalhe_vendas.ID as ID_DV, detalhe_vendas.ID_Produto as ID_P,"
                    + " detalhe_vendas.Preco, detalhe_vendas.Quantidade from vendas JOIN detalhe_vendas "
                    + "ON detalhe_vendas.ID_venda = vendas.ID  where vendas.Data_venda = STR_TO_DATE(?, '%d/%m/%Y') ";
        } else if (rbIDFun.isSelected()) {
            table = "n";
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
                if (table.equals("s")) {
                    rs.previous();
                    tbLista.setVisible(true);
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
                    tfID.setText(rs.getString("ID"));
                    tfIDFun.setText(rs.getString("ID_Funcionario"));
                    tfCPF.setText(rs.getString("CPF"));
                    tfQNTD.setText(rs.getString("Quantidade"));
                    tfPreco.setText(rs.getString("Preco"));
                    DateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");
                    try {
                        dt = dtf.parse(rs.getString("Data_venda"));
                    } catch (ParseException ex) {

                    }
                    DateFormat dtbr = new SimpleDateFormat("dd/MM/yyyy");
                    dtF = dtbr.format(dt);
                    tfDtV.setText(dtF);
                    tfIDV.setText(rs.getString("ID_DV"));
                    tfIDProd.setText(rs.getString("ID_P"));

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
                }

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
    }//GEN-LAST:event_btnRVendActionPerformed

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

    private void btnNVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNVendaActionPerformed
        InsertOperador in = new InsertOperador();
        ViewOperador VOp = new ViewOperador(email);
        in.InsertV(VOp, email);
        new ViewOperador(email).setVisible(true);
        this.dispose();
        Altv();
    }//GEN-LAST:event_btnNVendaActionPerformed

    private void tfIDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfIDKeyPressed
        //printa o código da tecla
        System.out.println(evt.getKeyCode());
        //printa o caracter da tecla
        System.out.println(evt.getKeyChar());
        //se o enter for pressionado, faz alguma coisa
        if (evt.getKeyCode() == VK_ENTER){
            
        }
    }//GEN-LAST:event_tfIDKeyPressed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        desconectar();
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        desconectar();
        System.exit(0);
    }//GEN-LAST:event_jButton5ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new InicioOp(email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnNVenda;
    private javax.swing.JButton btnRVend;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelConsultar;
    private javax.swing.JPanel jPanelDados;
    private javax.swing.JPanel jPanelDet;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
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
}
