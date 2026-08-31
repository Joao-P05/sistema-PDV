package View.Operador;

import static Conexão.conexao.con;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import Classes.InsertOperador;
import static Classes.InsertOperador.Altv;
import static java.awt.event.KeyEvent.VK_ENTER;
import javax.swing.ButtonGroup;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ViewOperador extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewOperador.class.getName());
    private static String Email;

    public JTextField tfID() {
        return tfCodB;
    }

    public JTextField tfQNTD() {
        return tfQNTD;
    }

    public void limpar() {
        tfCodB.setText("");
        tfQNTD.setText("");
        tfValorT.setText("");
        tfQTDET.setText("");
    }

    public ViewOperador(String email) {
        initComponents();
        setDefaultCloseOperation(ViewOperador.DO_NOTHING_ON_CLOSE);
        tfQTDET.setText(String.valueOf(0));
        tfValorT.setText(String.valueOf(0));
        tfCodB.requestFocus();
        this.Email = email;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnF = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        tfValorT = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        tfQTDET = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        btnPs = new javax.swing.JButton();
        tfQNTD = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAP = new javax.swing.JTextArea();
        tfCodB = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        btnF.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnF.setLabel("Finalizar Venda");
        btnF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(51, 51, 51));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Valor Total (R$):");

        jLabel3.setBackground(new java.awt.Color(51, 51, 51));
        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Quantidade:");

        jButton1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jButton1.setLabel("Cancelar Venda");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tfQTDET)
                    .addComponent(tfValorT, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE))
                .addContainerGap(26, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1)
                    .addComponent(btnF, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(tfValorT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(tfQTDET, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnF, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        btnPs.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnPs.setText("Confirmar");
        btnPs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPsActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setText("Quantidade:");

        txtAP.setColumns(20);
        txtAP.setRows(5);
        jScrollPane1.setViewportView(txtAP);

        tfCodB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfCodBActionPerformed(evt);
            }
        });
        tfCodB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfCodBKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfCodBKeyTyped(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel4.setText("Código de Barras:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(tfCodB, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPs, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfCodB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfQNTD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnPs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPsActionPerformed
        int resultQDV, resultQF;
        String sql, sqlDV, sqlV, sqlF;
        try {
            sql = "select ID, Nome, Descricao, Custo, Quantidade_estoque from produtos where Cod_Barra = ?";
            PreparedStatement stmN = con.prepareStatement(sql);
            stmN.setString(1, tfCodB.getText());
            ResultSet rs = stmN.executeQuery();

            if (rs.next()) {
                int qntd = Integer.parseInt(tfQNTD.getText());
                if(tfQNTD.getText().isEmpty()){
                    qntd = 1;
                    return;
                }

                txtAP.setVisible(true);
                txtAP.setWrapStyleWord(true);
                txtAP.append(rs.getString("Nome") + " - " + rs.getString("Descricao") + " - R$" + rs.getString("Custo") + "- x" + qntd + "\n");

                int qntdA = 0, qntdN = 0, totAtual = 0;
                double PrecoA = 0, VTotal = 0, Vn = 0;

                //verifica a quantidade atual de itens vendidos 
                qntdA = Integer.parseInt(tfQTDET.getText());
                //verifica o valor total de itens vendidos 
                PrecoA = Double.parseDouble(tfValorT.getText());
                //puxa o custo do produto vendido
                Double PrecoN = rs.getDouble("Custo");

                if (tfQNTD.getText().isEmpty()) {
                    qntdN = 1;
                } else {
                    qntdN = Integer.parseInt(tfQNTD.getText());
                }

                VTotal = PrecoA + (PrecoN * qntdN);
                Vn = PrecoN * qntdN;

                sqlF = "select ID from funcionarios where Email = ?";
                PreparedStatement stmF = con.prepareStatement(sqlF);
                stmF.setString(1, Email);
                ResultSet rsF = stmF.executeQuery();
                if (rsF.next()) {
                    resultQF = rsF.getInt(1);
                } else {
                    JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                    return;
                }

                sqlV = "select ID from vendas where ID_funcionario = ? ORDER BY ID DESC LIMIT 1";
                PreparedStatement stmV = con.prepareStatement(sqlV);
                stmV.setInt(1, resultQF);
                ResultSet rsV = stmV.executeQuery();
                if (rsV.next()) {
                    resultQDV = rsV.getInt(1);
                } else {
                    JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                    return;
                }
                totAtual = qntdA + qntdN;
                sqlDV = "insert into detalhe_vendas(ID_venda, ID_produto, Quantidade, Preco) VALUES (?, ?, ?, ?)";
                PreparedStatement stmDV = con.prepareStatement(sqlDV);
                stmDV.setInt(1, resultQDV);
                stmDV.setString(2, rs.getString("ID"));
                stmDV.setInt(3, qntdN);
                stmDV.setString(4, rs.getString("Custo"));
                int rsDV = stmDV.executeUpdate();

                if (rsDV > 0) {
                    limpar();
                    System.out.println("foi");
                    tfQTDET.setText(String.valueOf(totAtual));
                    tfValorT.setText(String.valueOf(VTotal));
                    tfCodB.setText("");
                    tfQNTD.setText("");
                    tfCodB.requestFocus();

                } else {
                    System.out.println("deu bosta");
                    JOptionPane.showMessageDialog(null, "Erro ao Gravar!");
                    System.out.println("v");
                }

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }


    }//GEN-LAST:event_btnPsActionPerformed

    private void btnFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFActionPerformed
        /*if (txtAP.getText().isEmpty()) {
            try {
                String sql = "delete from vendas order by ID DESC LIMIT 1";
                PreparedStatement stm = con.prepareStatement(sql);
                int Result1 = stm.executeUpdate();

                if (Result1 > 0) {
                    int ResultIDNV;
                    String sqlIDNV = "select ID from vendas ORDER BY ID DESC LIMIT 1";
                    PreparedStatement stmIDNV = con.prepareStatement(sqlIDNV);
                    ResultSet rsIDNV = stmIDNV.executeQuery();

                    if (rsIDNV.next()) {
                        ResultIDNV = rsIDNV.getInt(1);

                    } else {
                        JOptionPane.showMessageDialog(null, "Erro! ");
                        return;
                    }

                    int NvID = ResultIDNV + 1;

                    String sqlNvIDV = "ALTER TABLE vendas AUTO_INCREMENT = ?";
                    PreparedStatement stmNVIDV = con.prepareStatement(sqlNvIDV);
                    stmNVIDV.setInt(1, NvID);
                    int resultNVID = stmNVIDV.executeUpdate();

                } else if (Result1 > 0) {
                    JOptionPane.showMessageDialog(null, "Erro ao excluir!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }
        }*/
        InicioOp iOp = new InicioOp(Email);
        iOp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnFActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int ResultQV;
        String result;
        String ID = JOptionPane.showInputDialog(null, "Insira seu ID", "Cancelar venda", JOptionPane.QUESTION_MESSAGE);

        try {
            //procura o cargo do funcionario que está fazendo a venda
            String sqlF = "select Cargo from funcionarios where ID = ?;";
            PreparedStatement stmF = con.prepareStatement(sqlF);
            stmF.setString(1, ID);
            ResultSet rsF = stmF.executeQuery();
            if (rsF.next()) {
                result = rsF.getString("Cargo");
            } else {
                System.out.println("erro na consulta de cargo do funcionario.");
                return;
            }

            if (result.equals("Gerente") || result.equals("Admin")) {
                //busca a ultima venda feita, que consequentemente é a venda atual
                String sqlV = "select ID from vendas where ID = (select MAX(ID) from vendas);";
                PreparedStatement stmV = con.prepareStatement(sqlV);
                ResultSet rsV = stmV.executeQuery();
                if (rsV.next()) {
                    ResultQV = rsV.getInt(1);
                } else {
                    System.out.println("erro, venda não encontrada.");
                    return;
                } 
                
                //o trecho a seguir visa retornar os produtos selecionados de volta ao estoque
                int QP, QPDV, SQP;
                String sqlRtnP = "select ID_produto, Quantidade from detalhe_vendas where ID_venda = ?";
                PreparedStatement stmRtnP = con.prepareStatement(sqlRtnP);
                stmRtnP.setInt(1, ResultQV);
                ResultSet rsRtnP = stmRtnP.executeQuery();
                
                while(rsRtnP.next()){
                    QPDV = Integer.parseInt(rsRtnP.getString("Quantidade"));
                    String sqlQP = "select Quantidade_estoque from produtos where ID = ?";
                    PreparedStatement stmQP = con.prepareStatement(sqlQP);
                    stmQP.setString(1, rsRtnP.getString("ID_produto"));
                    ResultSet rsQP = stmQP.executeQuery();
                    if(rsQP.next()){
                        QP = rsQP.getInt(1);
                    }else{
                        return;
                    }
                    SQP = QP + QPDV;
                    
                    String sqlQNP = "UPDATE produtos SET Quantidade_estoque = ? WHERE ID = ?";
                    PreparedStatement stmQNP = con.prepareStatement(sqlQNP);
                    stmQNP.setInt(1, SQP);
                    stmQNP.setString(2, rsRtnP.getString("ID_produto"));
                    int rsQNP = stmQNP.executeUpdate();
                    if(rsQNP > 0){
                        System.out.println("FOIIIIIII!!!!!!!!!!!!!!");
                    }else{
                        System.out.println("algo de errado is wrong");;
                    }
                }
                String sqlDelDV = "delete from detalhe_vendas where ID_venda = ?";
                PreparedStatement stmDelDV = con.prepareStatement(sqlDelDV);
                stmDelDV.setInt(1, ResultQV);
                int rsDelDV = stmDelDV.executeUpdate();
                if (rsDelDV > 0) {
                    System.out.println("Dados excluidos com sucesso. \n Tabela: detalhe_vendas \n");
                    
                    String sqlDeleteV = "delete from vendas where ID = ?;";
                    PreparedStatement stmDelV = con.prepareStatement(sqlDeleteV);
                    stmDelV.setInt(1, ResultQV);
                    int rsDelV = stmDelV.executeUpdate();
                    if (rsDelV > 0) {
                        System.out.println("Dados excluidos com sucesso. \n Tabela: Vendas \n");

                    } else {
                        System.out.println("Erro na exclusão da venda. \n Tabela: Vendas");
                    }
                    tfValorT.setText("");
                    tfQTDET.setText("");
                    
                    
                } else {
                    System.out.println("erro na exclusão de dados. \n Tabela: detalhe_vendas \n");
                    
                }
                
                

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
            System.out.println(e);
        }
        
        /*
    try {
            String sqlV = "select ID from vendas order by ID DESC LIMIT 1";
            PreparedStatement stmV = con.prepareStatement(sqlV);
            ResultSet rsV = stmV.executeQuery();
            if (rsV.next()) {
                ResultQV = rsV.getInt(1);
            } else {
                JOptionPane.showMessageDialog(null, "Erro! ");
                return;
            }

            String sqlF = "select Cargo from funcionarios where ID = ?";
            PreparedStatement stmF = con.prepareStatement(sqlF);
            stmF.setString(1, ID);
            ResultSet rsF = stmF.executeQuery();

            if (rsF.next()) {
                result = rsF.getString("Cargo");
            } else {
                JOptionPane.showMessageDialog(null, "Erro! ");
                return;
            }

            if (result.equals("Gerente") || result.equals("Admin")) {
                try {
                    String sqlDlV = "delete from detalhe_vendas where ID_venda = ?";
                    PreparedStatement stmDlV = con.prepareStatement(sqlDlV);
                    stmDlV.setInt(1, ResultQV);
                    int Result = stmDlV.executeUpdate();

                    String sql = "delete from vendas where ID = (select MAX(ID) from vendas)";
                    PreparedStatement stm = con.prepareStatement(sql);
                    int Result1 = stm.executeUpdate();

                    if (Result1 > 0 ) {
                        JOptionPane.showMessageDialog(null, "Dados Excluídos com Sucesso!");
                        limpar();

                        int ResultIDNV, ResultIDND, ResultIDNDC;
                        String sqlIDNV = "select ID from vendas ORDER BY ID DESC LIMIT 1";
                        PreparedStatement stmIDNV = con.prepareStatement(sqlIDNV);
                        ResultSet rsIDNV = stmIDNV.executeQuery();

                        String sqlIDND = "select ID from detalhe_vendas ORDER BY ID DESC LIMIT 1";
                        PreparedStatement stmIDND = con.prepareStatement(sqlIDND);
                        ResultSet rsIDND = stmIDND.executeQuery();

                        if (rsIDNV.next() && rsIDND.next()) {
                            ResultIDNV = rsIDNV.getInt(1);
                            ResultIDND = rsIDND.getInt(1);

                        } else {
                            JOptionPane.showMessageDialog(null, "Erro! no selects ");
                            return;
                            
                        }

                        String sqlIDNDC = "select COUNT(*) from detalhe_vendas WHERE ID_Venda = ?";
                        PreparedStatement stmIDNDC = con.prepareStatement(sqlIDNDC);
                        stmIDNDC.setInt(1, ResultIDNV);
                        ResultSet rsIDNDC = stmIDNDC.executeQuery();
                        if (rsIDNDC.next()) {
                            ResultIDNDC = rsIDNDC.getInt(1);
                        } else {
                            JOptionPane.showMessageDialog(null, "Erro! na contagem vendas ");
                            return;
                        }

                        int NvID = ResultIDNV + 1;
                        int NvIDD = (ResultIDND - ResultIDNDC) + 1;

                        String sqlNvIDV = "ALTER TABLE vendas AUTO_INCREMENT = ?";
                        PreparedStatement stmNVIDV = con.prepareStatement(sqlNvIDV);
                        stmNVIDV.setInt(1, NvID);
                        int resultNVID = stmNVIDV.executeUpdate();

                        String sqlNvIDDV = "ALTER TABLE detalhe_vendas AUTO_INCREMENT = ?";
                        PreparedStatement stmNVIDD = con.prepareStatement(sqlNvIDDV);
                        stmNVIDD.setInt(1, NvIDD);
                        int resultNVIDD = stmNVIDD.executeUpdate();

                    } else if (Result1 > 0) {
                        JOptionPane.showMessageDialog(null, "Dados Excluídos com Sucesso!");
                        limpar();

                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao excluir!");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Erro! " + e);
                }
            } else {
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
         */
    }//GEN-LAST:event_jButton1ActionPerformed

    private void tfCodBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfCodBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfCodBActionPerformed

    private void tfCodBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCodBKeyPressed
        if (evt.getKeyCode() == VK_ENTER) {
            System.out.println(evt.getKeyCode());
            int resultQDV, resultQF;
            String sql, sqlDV, sqlV, sqlF;
            try {
                sql = "select ID, Nome, Descricao, Custo, Quantidade_estoque from produtos where ID = ?";
                PreparedStatement stmN = con.prepareStatement(sql);
                stmN.setString(1, tfCodB.getText());
                ResultSet rs = stmN.executeQuery();

                if (rs.next()) {

                    txtAP.setVisible(true);
                    txtAP.setWrapStyleWord(true);
                    txtAP.append(rs.getString("Nome") + " - " + rs.getString("Descricao") + " - R$" + rs.getString("Custo") + "\n");

                    int qntdA = 0, qntdN = 0;
                    int totAtual = 0;
                    double PrecoA = 0;
                    double VTotal = 0;
                    double Vn = 0;

                    //verifica a quantidade atual de itens vendidos 
                    qntdA = Integer.parseInt(tfQTDET.getText());
                    //verifica o valor total de itens vendidos 
                    PrecoA = Double.parseDouble(tfValorT.getText());
                    //puxa o custo do produto vendido
                    Double PrecoN = rs.getDouble("Custo");

                    if (tfQNTD.getText().isEmpty()) {
                        qntdN = 1;
                    } else {
                        qntdN = Integer.parseInt(tfQNTD.getText());
                    }
                    
                    //O trecho a seguir tira a quantidade selecionada de itens do estoque desse item 
                    int estoque, estoqueDimin;
                    String sqlPQP = "select Quantidade_estoque from produtos where ID = ?";
                    PreparedStatement stmPQP = con.prepareStatement(sqlPQP);
                    stmPQP.setString(1, rs.getString("ID"));
                    ResultSet rsPQP = stmPQP.executeQuery();
                    if(rsPQP.next()){
                        estoque = Integer.parseInt(rsPQP.getString("Quantidade_estoque"));
                    }else{
                        return;
                    }
                    estoqueDimin = estoque - qntdN;
                    
                    String sqlMQ = "UPDATE produtos SET Quantidade_estoque = ? where ID = ?";
                    PreparedStatement stmMQ = con.prepareStatement(sqlMQ);
                    stmMQ.setInt(1, estoqueDimin);
                    stmMQ.setString(2, rs.getString("ID"));
                    int rsMQ = stmMQ.executeUpdate();
                    if(rsMQ > 0){
                        System.out.println("Estoque alterado com sucesso");
                    }else{
                        System.out.println("Erro ao alterar o estoque");
                    }
                    
                    
                    VTotal = PrecoA + (PrecoN * qntdN);
                    Vn = PrecoN * qntdN;

                    sqlF = "select ID from funcionarios where Email = ?";
                    PreparedStatement stmF = con.prepareStatement(sqlF);
                    stmF.setString(1, Email);
                    ResultSet rsF = stmF.executeQuery();
                    if (rsF.next()) {
                        resultQF = rsF.getInt(1);
                    } else {
                        JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                        return;
                    }

                    sqlV = "select ID from vendas where ID_funcionario = ? ORDER BY ID DESC LIMIT 1";
                    PreparedStatement stmV = con.prepareStatement(sqlV);
                    stmV.setInt(1, resultQF);
                    ResultSet rsV = stmV.executeQuery();
                    if (rsV.next()) {
                        resultQDV = rsV.getInt(1);
                    } else {
                        JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                        return;
                    }
                    totAtual = qntdA + qntdN;
                    sqlDV = "insert into detalhe_vendas(ID_venda, ID_produto, Quantidade, Preco) VALUES (?, ?, ?, ?)";
                    PreparedStatement stmDV = con.prepareStatement(sqlDV);
                    stmDV.setInt(1, resultQDV);
                    stmDV.setString(2, rs.getString("ID"));
                    stmDV.setInt(3, qntdN);
                    stmDV.setString(4, rs.getString("Custo"));
                    int rsDV = stmDV.executeUpdate();

                    if (rsDV > 0) {
                        limpar();

                        tfQTDET.setText(String.valueOf(totAtual));
                        tfValorT.setText(String.valueOf(VTotal));
                        tfCodB.setText("");
                        tfQNTD.setText("");
                        tfCodB.requestFocus();

                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao Gravar!");
                    }

                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro! " + e);
            }

        }
    }//GEN-LAST:event_tfCodBKeyPressed

    private void tfCodBKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCodBKeyTyped
    }//GEN-LAST:event_tfCodBKeyTyped

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ViewOperador(Email).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnF;
    private javax.swing.JButton btnPs;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField tfCodB;
    private javax.swing.JTextField tfQNTD;
    private javax.swing.JTextField tfQTDET;
    private javax.swing.JTextField tfValorT;
    private javax.swing.JTextArea txtAP;
    // End of variables declaration//GEN-END:variables
}
