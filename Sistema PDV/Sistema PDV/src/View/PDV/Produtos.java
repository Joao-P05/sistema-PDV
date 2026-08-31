package View.PDV;

import Classes.CtrlAcesso;
import static Conexão.conexao.con;
import Inicio.Tinicial;
import View.Operador.ViewOperador;
import View.PDV.Categorias;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import static java.awt.event.KeyEvent.VK_ENTER;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;

public class Produtos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Produtos.class.getName());
    private static String Email;

    public JButton getBtnExcluir() {
        return btnExcluir;
    }

    public JButton getBtnEditar() {
        return btnEditar;
    }

    public JButton getBtnInserir() {
        return btnInserir;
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

            tfCod.setEditable(false);
            tfCod.setBackground(fundoB);
        } else if (rbCod.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(false);
            tfNome.setBackground(fundoB);

            tfCod.setEditable(true);
            tfCod.setBackground(fundoA);
            tfCod.requestFocus();

        } else if (rbNome.isSelected()) {
            tfID.setEditable(false);
            tfID.setBackground(fundoB);

            tfNome.setEditable(true);
            tfNome.setBackground(fundoA);
            tfNome.requestFocus();

            tfCod.setEditable(false);
            tfCod.setBackground(fundoB);
        }

    }

    public void limpar() {
        tfID.setText("");
        tfNome.setText("");
        tfCod.setText("");
        tfDescr.setText("");
        tfCdForn.setText("");
        tfCdCat.setText("");
        tfEstqMin.setText("");
        tfQntdEst.setText("");
        tfCusto.setText("");
        tfCusto.setText("R$");
        tfPorcLucr.setText("");
        tfVenda.setText("");
        tfStatus.setText("");
        tfCat.setText("");
        tfDescrCat.setText("");
        tfNomeArq.setText("");
        tfPath.setText("");
        tfCodB.setText("");
        Icon.setIcon(null);
    }

    public void pmsTxt(boolean pms) {
        tfID.setEnabled(pms);
        tfNome.setEnabled(pms);
        tfCod.setEnabled(pms);
        tfDescr.setEnabled(pms);
        tfCdForn.setEnabled(pms);
        tfCdCat.setEnabled(pms);
        tfEstqMin.setEnabled(pms);
        tfQntdEst.setEnabled(pms);
        tfCusto.setEnabled(pms);
        tfCusto.setEnabled(pms);
        tfPorcLucr.setEnabled(pms);
        tfVenda.setEnabled(pms);
        tfStatus.setEnabled(pms);
        tfCat.setEnabled(pms);
        tfDescrCat.setEnabled(pms);
        tfNomeArq.setEnabled(pms);
        tfPath.setEnabled(pms);
        tfCodB.setEnabled(pms);
    }

    public void EditText() {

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

    public Produtos(String Email) {
        initComponents();
        aplicarBorda(jPanel4, "Consultar por");
        Font fonteCabecalho = new Font("Century Gothic", Font.PLAIN, 12);
        Font fonteConteudo = new Font("Century Gothic", Font.PLAIN, 11);
        personalizarTabela(tbLista, null, fonteCabecalho, fonteConteudo);

        this.Email = Email;
        CtrlAcesso acess = new CtrlAcesso();
        acess.CtrlProd(this, Email);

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
        Gbuttons.add(rbCod);
        Gbuttons.clearSelection();

        btnGrav.setEnabled(false);
        btnCons.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnEditar.setEnabled(false);

        tfCdForn.setEditable(false);
        tfCdCat.setEditable(false);
        tfID.setEditable(false);
        tfCat.setEditable(false);
        tfDescrCat.setEditable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        FC = new javax.swing.JFileChooser();
        jPanel1 = new javax.swing.JPanel();
        tfNome = new javax.swing.JTextField();
        tfCod = new javax.swing.JTextField();
        tfDescr = new javax.swing.JTextField();
        tfID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        tfCdForn = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        tfCdCat = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tfEstqMin = new javax.swing.JTextField();
        tfQntdEst = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        tfCusto = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        tfVenda = new javax.swing.JTextField();
        tfStatus = new javax.swing.JTextField();
        tfCat = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        btnSrcF = new javax.swing.JButton();
        btnSrcC = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        tfCodB = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        tfDescrCat = new javax.swing.JTextField();
        tfPorcLucr = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        rbID = new javax.swing.JRadioButton();
        rbNome = new javax.swing.JRadioButton();
        rbCod = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        btnCons = new javax.swing.JButton();
        btnInserir = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        btnGrav = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbLista = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        tfNomeArq = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        tfPath = new javax.swing.JTextField();
        Icon = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        tfNome.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfNomeKeyPressed(evt);
            }
        });

        tfCod.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCod.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfCodKeyPressed(evt);
            }
        });

        tfDescr.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfID.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfIDKeyPressed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Nome:");

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setText("ID:");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setText("Código:");

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("Descrição:");

        tfCdForn.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel5.setText("ID do Fornecedor:");

        tfCdCat.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCdCat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfCdCatActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel6.setText("ID da Categoria:");

        jLabel7.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel7.setText("Quantidade no Estoque:");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel8.setText("Estoque Mínimo:");

        tfEstqMin.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfQntdEst.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel11.setText("Custo de Venda:");

        tfCusto.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCusto.setText("R$");

        jLabel13.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel13.setText("Venda:");

        jLabel14.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel14.setText("Status:");

        tfVenda.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfStatus.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        tfCat.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfCatMouseClicked(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel15.setText("Categoria:");

        btnSrcF.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnSrcF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/lupa.png"))); // NOI18N
        btnSrcF.setPreferredSize(new java.awt.Dimension(24, 24));
        btnSrcF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSrcFActionPerformed(evt);
            }
        });

        btnSrcC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/lupa.png"))); // NOI18N
        btnSrcC.setPreferredSize(new java.awt.Dimension(24, 24));
        btnSrcC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSrcCActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel9.setText("Código de barras:");

        tfCodB.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfCodB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfCodBMouseClicked(evt);
            }
        });
        tfCodB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfCodBActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel16.setText("Descrição da Categoria:");

        tfDescrCat.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tfDescrCat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfDescrCatMouseClicked(evt);
            }
        });

        tfPorcLucr.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel12.setText("Porcentagem de Lucro:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(tfNome, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel5)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(tfCdForn, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(btnSrcF, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jLabel8))
                                    .addGap(69, 69, 69))
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel11)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(tfCod, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(tfEstqMin, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 123, Short.MAX_VALUE)
                                .addComponent(tfCusto, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(tfVenda, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(tfCat, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(jLabel12)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(tfQntdEst, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 84, Short.MAX_VALUE)
                                .addComponent(tfStatus, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(tfDescrCat, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfPorcLucr, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(tfCdCat)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSrcC, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(tfDescr, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(tfCodB, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 376, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfCod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfCdForn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSrcF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfEstqMin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfCusto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfDescr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfCdCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSrcC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfQntdEst, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfDescrCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfPorcLucr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfCodB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

        rbCod.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        rbCod.setText("Código");
        rbCod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbCodActionPerformed(evt);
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
                    .addComponent(rbCod))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rbID)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbCod)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnCons.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnCons.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/consultar.png"))); // NOI18N
        btnCons.setText("Consultar");
        btnCons.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnCons.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnCons.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsActionPerformed(evt);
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

        btnEditar.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/editar2.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCons, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addGap(27, 27, 27)
                            .addComponent(btnInserir, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnGrav, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCons, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInserir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGrav, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                "Nome", "ID", "Código", "Descrição", "Cod. Forn", "Cod. Categ", "Estoq. Min", "Qntd", "Custo", "% de lucro", "Venda", "Status", "Codigo", "Categoria", "Desc"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel17.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel17.setText("Nome do arquivo:");

        jButton1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton1.setText("Procurar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel18.setText("Caminho do arquivo:");

        Icon.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Icon.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Icon.setMaximumSize(new java.awt.Dimension(283, 245));
        Icon.setMinimumSize(new java.awt.Dimension(283, 245));
        Icon.setPreferredSize(new java.awt.Dimension(283, 245));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17)
                    .addComponent(tfPath, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Icon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfNomeArq, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Icon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfNomeArq, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfPath, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(jButton1)
                        .addGap(100, 100, 100)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbIDActionPerformed
        PsPor();
        limpar();
        btnCons.setEnabled(true);
    }//GEN-LAST:event_rbIDActionPerformed

    private void rbNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbNomeActionPerformed
        PsPor();
        limpar();
        btnCons.setEnabled(true);
    }//GEN-LAST:event_rbNomeActionPerformed

    private void rbCodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbCodActionPerformed
        PsPor();
        limpar();
        btnCons.setEnabled(true);
    }//GEN-LAST:event_rbCodActionPerformed

    private void btnConsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsActionPerformed
        String pesquisa = null, sql = "", table = "n";
        if (rbID.isSelected()) {
            table = "n";
            sql = "select produtos.*, fornecedores.ID as ID_Forn, categoria.ID as ID_Cat, categoria.Nome as Nome_cat,"
                    + " categoria.Descricao as Descr_cat from produtos JOIN fornecedores"
                    + " ON fornecedores.ID = produtos.Cod_fornecedor JOIN categoria ON categoria.ID = produtos.Cod_categoria "
                    + "where produtos.ID = ?";
            pesquisa = tfID.getText();
        } else if (rbNome.isSelected()) {
            table = "s";
            sql = "select produtos.*, fornecedores.ID as ID_Forn, categoria.ID as ID_Cat, categoria.Nome as Nome_cat,"
                    + " categoria.Descricao as Descr_cat from produtos JOIN fornecedores"
                    + " ON fornecedores.ID = produtos.Cod_fornecedor JOIN categoria ON categoria.ID = produtos.Cod_categoria "
                    + "where produtos.Nome LIKE ?";
            pesquisa = tfNome.getText() + "%";
        } else if (rbCod.isSelected()) {
            table = "s";
            sql = "select produtos.*, fornecedores.ID as ID_Forn, categoria.ID as ID_Cat, categoria.Nome as Nome_cat,"
                    + " categoria.Descricao as Descr_cat from produtos JOIN fornecedores"
                    + " ON fornecedores.ID = produtos.Cod_fornecedor JOIN categoria ON categoria.ID = produtos.Cod_categoria "
                    + "where produtos.Codigo = ?";
            pesquisa = tfCod.getText();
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
                    model.setRowCount(0);
                    while (rs.next()) {
                        String[] linha = new String[]{
                            rs.getString("Nome"),
                            rs.getString("ID"),
                            rs.getString("Codigo"),
                            rs.getString("Descricao"),
                            rs.getString("Cod_fornecedor"),
                            rs.getString("Cod_categoria"),
                            rs.getString("Estoque_minimo"),
                            rs.getString("Quantidade_estoque"),
                            rs.getString("Custo"),
                            rs.getString("Porcentagem_lucro"),
                            rs.getString("Venda"),
                            rs.getString("Status"),
                            rs.getString("Cod_Barra"),
                            rs.getString("Nome_cat"),
                            rs.getString("Descr_cat")
                        };
                        model.addRow(linha);

                    }

                } else {
                    tfID.setText(rs.getString("ID"));
                    tfCod.setText(rs.getString("Codigo"));
                    tfNome.setText(rs.getString("Nome"));
                    tfDescr.setText(rs.getString("Descricao"));
                    tfCdForn.setText(rs.getString("Cod_fornecedor"));
                    tfCdCat.setText(rs.getString("Cod_categoria"));
                    tfEstqMin.setText(rs.getString("Estoque_minimo"));
                    tfQntdEst.setText(rs.getString("Quantidade_estoque"));
                    tfCusto.setText(rs.getString("Custo"));
                    tfPorcLucr.setText(rs.getString("Porcentagem_lucro"));
                    tfVenda.setText(rs.getString("Venda"));
                    tfStatus.setText(rs.getString("Status"));
                    tfCodB.setText(rs.getString("Cod_Barra"));
                    tfCat.setText(rs.getString("Nome_cat"));
                    tfDescrCat.setText(rs.getString("Descr_cat"));

                    try {

                        String Path = rs.getString("caminhoImg");
                        File arq = new File(Path);
                        String Nome = arq.getName();
                        BufferedImage imgP = ImageIO.read(new File(Path));
                        ImageIcon icon = new ImageIcon(imgP.getScaledInstance(Icon.getWidth(), Icon.getHeight(),
                                java.awt.Image.SCALE_DEFAULT));

                        Icon.setIcon(icon);
                        tfNomeArq.setText(Nome);
                        tfPath.setText(Path);

                    } catch (Exception e) {
                        System.out.println(e);
                    }

                }
                tfID.setBackground(fundoB);
                tfCod.setBackground(fundoB);
                tfNome.setBackground(fundoB);
                tfCod.setEditable(true);
                tfNome.setEditable(true);
                ButtonGroup Gbuttons = new ButtonGroup();
                Gbuttons.add(rbID);
                Gbuttons.add(rbNome);
                Gbuttons.add(rbCod);
                Gbuttons.clearSelection();

                btnExcluir.setEnabled(true);
                btnEditar.setEnabled(true);

            } else {
                JOptionPane.showMessageDialog(null, "Dados não localizados!");
                if (rbID.isSelected()) {
                    tfID.setText("");
                    tfID.requestFocus();
                }
                if (rbNome.isSelected()) {
                    tfNome.setText("");
                    tfNome.requestFocus();
                }
                if (rbCod.isSelected()) {
                    tfCod.setText("");
                    tfCod.requestFocus();
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }

    }//GEN-LAST:event_btnConsActionPerformed

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed
        int result, resultf, insert;
        String sql, sqlF, sqlD, Nome, Cod, Descr, CodForn, CodCat, EstMin, QntdEst, Custo, PorcLcr, Venda, Status, Cat, DescrCat, email, CodBarra, Caminho, resultName, resultDescr, resultID;
        Nome = tfNome.getText();
        Cod = tfCod.getText();
        Descr = tfDescr.getText();
        CodForn = tfCdForn.getText();
        CodCat = tfCdCat.getText();
        EstMin = tfEstqMin.getText();
        QntdEst = tfQntdEst.getText();
        Custo = tfCusto.getText();
        PorcLcr = tfPorcLucr.getText();
        Venda = tfVenda.getText();
        Status = tfStatus.getText();
        CodBarra = tfCodB.getText();
        Cat = tfCat.getText();
        DescrCat = tfDescrCat.getText();
        Caminho = tfPath.getText();

        try {

            int categoriaId = Integer.parseInt(CodCat);

            sqlF = "Select ID from fornecedores where ID = ?";
            PreparedStatement stmF = con.prepareStatement(sqlF);
            stmF.setString(1, CodForn);
            ResultSet resultF = stmF.executeQuery();
            if (resultF.next()) {
                resultf = resultF.getInt(1);
            } else {
                JOptionPane.showMessageDialog(null, "Fornecedor com esse ID não existe!");
                return;
            }

            sql = "INSERT INTO Produtos("
                    + "Nome, Codigo, Descricao, Cod_fornecedor, Cod_categoria, "
                    + "Estoque_minimo, Quantidade_estoque, Custo, Porcentagem_lucro, Venda, Status, Cod_Barra, caminhoImg)"
                    + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Nome);
            stm.setString(2, Cod);
            stm.setString(3, Descr);
            stm.setInt(4, resultf);
            stm.setInt(5, categoriaId);
            stm.setString(6, EstMin);
            stm.setString(7, QntdEst);
            stm.setString(8, Custo);
            stm.setString(9, PorcLcr);
            stm.setString(10, Venda);
            stm.setString(11, Status);
            stm.setString(12, CodBarra);
            stm.setString(13, Caminho);

            result = stm.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Dados Gravados com Sucesso!");
                limpar();
                ButtonGroup Gbuttons = new ButtonGroup();
                Gbuttons.add(rbID);
                Gbuttons.add(rbNome);
                Gbuttons.add(rbCod);
                Gbuttons.clearSelection();

                tfNome.setBackground(fundoB);
                tfID.setBackground(fundoB);
                tfCod.setBackground(fundoB);
                model.setRowCount(0);

                tfCod.setEditable(true);
                tfNome.setEditable(true);

                btnGrav.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao Gravar!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }

    }//GEN-LAST:event_btnInserirActionPerformed

    private void btnGravActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravActionPerformed
        int resultC, resultP, opcao;
        String sqlP, sqlC;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Gravar as alterações?", "Alteração", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

        if (opcao == 0) {
            try {
                sqlP = "UPDATE produtos SET "
                        + "Codigo = ?, "
                        + "Nome = ?, "
                        + "Descricao = ?, "
                        + "Cod_fornecedor = ?, "
                        + "Cod_categoria = ?, "
                        + "Estoque_Minimo = ?, "
                        + "Quantidade_estoque = ?, "
                        + "Custo = ?, "
                        + "Porcentagem_lucro = ?, "
                        + "Venda = ?, "
                        + "Status = ?, "
                        + "Cod_Barra = ?, "
                        + "caminhoImg = ? "
                        + "WHERE ID = ?";

                sqlC = "UPDATE categoria SET "
                        + "Nome = ?, "
                        + "Descricao = ? "
                        + "WHERE ID = ?";

                PreparedStatement stmC = con.prepareStatement(sqlC,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                stmC.setString(1, tfCat.getText());
                stmC.setString(2, tfDescr.getText());
                stmC.setString(3, tfCdCat.getText());

                resultC = stmC.executeUpdate();

                PreparedStatement stmP = con.prepareStatement(sqlP,
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                stmP.setString(1, tfCod.getText());
                stmP.setString(2, tfNome.getText());
                stmP.setString(3, tfDescr.getText());
                stmP.setString(4, tfCdForn.getText());
                stmP.setString(5, tfCdCat.getText());
                stmP.setString(6, tfEstqMin.getText());
                stmP.setString(7, tfQntdEst.getText());
                stmP.setString(8, tfCusto.getText());
                stmP.setString(9, tfPorcLucr.getText());
                stmP.setString(10, tfVenda.getText());
                stmP.setString(11, tfStatus.getText());
                stmP.setString(12, tfCodB.getText());
                stmP.setString(13, tfPath.getText());
                stmP.setString(14, tfID.getText());

                resultP = stmP.executeUpdate();

                if (resultC > 0 && resultP > 0) {
                    JOptionPane.showMessageDialog(null, "Dados Alterados com Sucesso!");
                    limpar();
                    btnGrav.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao alterar!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }
    }//GEN-LAST:event_btnGravActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        pmsTxt(false);
        btnGrav.setEnabled(true);
        btnCons.setEnabled(false);
        btnInserir.setEnabled(false);
        btnExcluir.setEnabled(false);
        tfID.setEditable(false);
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int result, opcao;
        String sql;
        Object[] options = {"Sim", "Não"};
        opcao = JOptionPane.showOptionDialog(null, "Confirma a exclusão?", "Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        if (opcao == 0) {
            ButtonGroup Gbuttons = new ButtonGroup();
            Gbuttons.add(rbID);
            Gbuttons.add(rbNome);
            Gbuttons.add(rbCod);
            Gbuttons.clearSelection();
            tfNome.setBackground(fundoB);
            tfID.setBackground(fundoB);
            tfCod.setBackground(fundoB);
            model.setRowCount(0);
            try {
                sql = "delete from produtos where id = ?";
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

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        pmsTxt(true);
        limpar();
        model.setRowCount(0);
        tfNome.setBackground(fundoB);
        tfID.setBackground(fundoB);
        tfCod.setBackground(fundoB);
        model.setRowCount(0);

        tfCod.setEditable(true);
        tfNome.setEditable(true);
        tfCod.setEnabled(true);

        btnGrav.setEnabled(false);
        btnCons.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnEditar.setEnabled(false);

        tfID.setEditable(false);
        tfNome.setEditable(false);
        tfCod.setEditable(false);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btnSrcFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSrcFActionPerformed
        try {
            String resultN;
            int resultID;
            String sql = "select nome, ID from fornecedores";
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            ArrayList<String> lista = new ArrayList<>();

            while (rs.next()) {
                resultN = rs.getString("Nome");
                resultID = rs.getInt("ID");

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
                //o método split é bem interessante, ele quebra uma String em forma de vetor pra usar apenas alguma parte dele.
                String[] partes = selecionado.split(" - ");
                //aqui em cima eu basicamente separei a string usando como "muro" o - que fica entre o ID e o nome. Absolute método
                String nome = partes[1];
                String sqlSF = "select ID from fornecedores where Nome = ?";
                PreparedStatement stmSF = con.prepareStatement(sqlSF);
                stmSF.setString(1, nome);
                ResultSet rsSF = stmSF.executeQuery();

                if (rsSF.next()) {
                    tfCdForn.setText(rsSF.getString("ID"));
                } else {
                    System.out.println("erro");
                }
            } else {
                System.out.println("Cancelado");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnSrcFActionPerformed

    private void btnSrcCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSrcCActionPerformed
        try {
            String resultN;
            int resultID;
            String sqlC = "select nome, ID, Descricao from categoria";
            PreparedStatement stm = con.prepareStatement(sqlC);
            ResultSet rs = stm.executeQuery();

            ArrayList<String> lista = new ArrayList<>();

            while (rs.next()) {
                resultN = rs.getString("Nome");
                resultID = rs.getInt("ID");

                lista.add(resultID + " - " + resultN);
            }
            lista.add("Adicionar categoria");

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
                if (selecionado.equals("Adicionar categoria")) {
                    Categorias cat = new Categorias();
                    cat.setVisible(true);
                } else {
                    String[] partes = selecionado.split(" - ");
                    String nome = partes[1];
                    String sqlSF = "select ID, Nome, Descricao from categoria where Nome = ?";
                    PreparedStatement stmSF = con.prepareStatement(sqlSF);
                    stmSF.setString(1, nome);
                    ResultSet rsSF = stmSF.executeQuery();

                    if (rsSF.next()) {
                        tfCdCat.setText(rsSF.getString("ID"));
                        tfCat.setText(rsSF.getString("Nome"));
                        tfDescrCat.setText(rsSF.getString("Descricao"));
                    } else {
                        System.out.println("erro");
                    }
                }

            } else {
                System.out.println("Cancelado");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
    }//GEN-LAST:event_btnSrcCActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        File arquivo;
        String nome_arq, path;
        BufferedImage imagem;
        FC.setFileFilter(new FileNameExtensionFilter("Arquivos de imagem", "png", "jpg"));
        FC.setAcceptAllFileFilterUsed(false);
        if (FC.showOpenDialog(null) == 0);
        {
            arquivo = FC.getSelectedFile();
            nome_arq = FC.getName(arquivo);
            path = arquivo.getAbsolutePath();
            tfPath.setText(path);
            tfNomeArq.setText(nome_arq);
            try {
                imagem = ImageIO.read(arquivo);
                ImageIcon icon = new ImageIcon(imagem.getScaledInstance(Icon.getWidth(), Icon.getHeight(),
                        java.awt.Image.SCALE_DEFAULT));
                Icon.setIcon(icon);

            } catch (IOException e) {
                System.out.println(e);

            }
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void tfCodBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfCodBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfCodBActionPerformed

    private void tfIDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfIDKeyPressed
        if (rbID.isSelected() && evt.getKeyCode() == VK_ENTER) {
            btnCons.doClick();
        }
    }//GEN-LAST:event_tfIDKeyPressed

    private void tfNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfNomeKeyPressed
        if (rbNome.isSelected() && evt.getKeyCode() == VK_ENTER) {
            btnCons.doClick();
        }
    }//GEN-LAST:event_tfNomeKeyPressed

    private void tfCodKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCodKeyPressed
        if (rbCod.isSelected() && evt.getKeyCode() == VK_ENTER) {
            btnCons.doClick();
        }
    }//GEN-LAST:event_tfCodKeyPressed

    private void tfCodBMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfCodBMouseClicked
    }//GEN-LAST:event_tfCodBMouseClicked

    private void tfCatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfCatMouseClicked
        tfCat.setText("");
    }//GEN-LAST:event_tfCatMouseClicked

    private void tfDescrCatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfDescrCatMouseClicked
        tfDescrCat.setText("");
    }//GEN-LAST:event_tfDescrCatMouseClicked

    private void tfCdCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfCdCatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfCdCatActionPerformed

    private void tbListaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbListaMouseClicked
        int l;
        l = tbLista.getSelectedRow();

        tfNome.setText((String) tbLista.getValueAt(l, 0));
        tfID.setText((String) tbLista.getValueAt(l, 1));
        tfCod.setText((String) tbLista.getValueAt(l, 2));
        tfDescr.setText((String) tbLista.getValueAt(l, 3));
        tfCdForn.setText((String) tbLista.getValueAt(l, 4));
        tfCdCat.setText((String) tbLista.getValueAt(l, 5));
        tfEstqMin.setText((String) tbLista.getValueAt(l, 6));
        tfQntdEst.setText((String) tbLista.getValueAt(l, 7));
        tfCusto.setText((String) tbLista.getValueAt(l, 8));
        tfPorcLucr.setText((String) tbLista.getValueAt(l, 9));
        tfVenda.setText((String) tbLista.getValueAt(l, 10));
        tfStatus.setText((String) tbLista.getValueAt(l, 11));
        tfCodB.setText((String) tbLista.getValueAt(l, 12));
        tfCat.setText((String) tbLista.getValueAt(l, 13));
        tfDescrCat.setText((String) tbLista.getValueAt(l, 14));

        try {
            String path;
            String sql = "select caminhoImg from produtos where ID = ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, tbLista.getValueAt(l, 1).toString());
            ResultSet result = stm.executeQuery();
            if (result.next()) {
                path = result.getString("caminhoImg");
            } else {
                System.out.println("erro ao procurar o caminho da imagem");
                return;
            }

            String Path = path;
            File arq = new File(Path);
            String Nome = arq.getName();
            BufferedImage imgP = ImageIO.read(new File(Path));
            ImageIcon icon = new ImageIcon(imgP.getScaledInstance(271, 273,
                    java.awt.Image.SCALE_DEFAULT));
            
            Icon.setIcon(icon);
            tfNomeArq.setText(Nome);
            tfPath.setText(Path);
        } catch (IOException i) {
            System.out.println(i);
        } catch (SQLException e) {
            System.out.println(e);
        }

    }//GEN-LAST:event_tbListaMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Produtos(Email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JFileChooser FC;
    private javax.swing.JLabel Icon;
    private javax.swing.JButton btnCons;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnGrav;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnSrcC;
    private javax.swing.JButton btnSrcF;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbCod;
    private javax.swing.JRadioButton rbID;
    private javax.swing.JRadioButton rbNome;
    private javax.swing.JTable tbLista;
    private javax.swing.JTextField tfCat;
    private javax.swing.JTextField tfCdCat;
    private javax.swing.JTextField tfCdForn;
    private javax.swing.JTextField tfCod;
    private javax.swing.JTextField tfCodB;
    private javax.swing.JTextField tfCusto;
    private javax.swing.JTextField tfDescr;
    private javax.swing.JTextField tfDescrCat;
    private javax.swing.JTextField tfEstqMin;
    private javax.swing.JTextField tfID;
    private javax.swing.JTextField tfNome;
    private javax.swing.JTextField tfNomeArq;
    private javax.swing.JTextField tfPath;
    private javax.swing.JTextField tfPorcLucr;
    private javax.swing.JTextField tfQntdEst;
    private javax.swing.JTextField tfStatus;
    private javax.swing.JTextField tfVenda;
    // End of variables declaration//GEN-END:variables
}
