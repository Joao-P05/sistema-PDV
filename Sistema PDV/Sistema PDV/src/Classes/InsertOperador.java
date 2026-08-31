package Classes;

import static Conexão.conexao.con;
import View.Operador.ViewOperador;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import static Conexão.conexao.conectar;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import javax.swing.JTextField;

public class InsertOperador {
    
    public void InsertV(ViewOperador tela, String Email) {
        LocalDate dataAtual = LocalDate.now();
        try {
            
            int resultQF;
            String sql, sqlF, ID, QNTD;
            ID = tela.tfID().toString();
            QNTD = tela.tfQNTD().toString();

            sqlF = "select ID from funcionarios where Email = ?";
            PreparedStatement stmF = con.prepareStatement(sqlF);
            stmF.setString(1, Email);
            ResultSet rs = stmF.executeQuery();
            if(rs.next()){
                resultQF = rs.getInt(1);
                
            }else{
                JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                return;
            }
           
            
            sql = "insert into Vendas(Data_Venda, ID_Funcionario) VALUES (?, ?)";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, dataAtual.toString());
            stm.setInt(2, resultQF);
            int result = stm.executeUpdate();
            if(result > 0){
                System.out.println("Venda iniciada com sucesso");
            }else{
                System.out.println("error");
            } 
           
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }

    }
    public static void Altv(){
        String CPF;
        
        JTextField campo = new JTextField();
        Object[] msg = {
          "Informar CPF?", campo  
        };
        String[] opcoes = {"Informar", "Não Informar"};
        int mensagem = JOptionPane.showOptionDialog(
        null,
        msg,
        "Informação de CPF",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.PLAIN_MESSAGE,
        null, 
        opcoes,
        opcoes[0]
        );
        
        if(mensagem == 0){
            CPF = campo.getText();
            System.out.println(CPF);
        }else if(mensagem == 1){
            CPF = "CPF não informado!";
        }else{
            return;
        }
        
        try{
            int resultQID;
            String sqlAlt, sqlID;
            sqlID = "SELECT ID from Vendas ORDER BY ID DESC LIMIT 1";
            PreparedStatement stm = con.prepareStatement(sqlID);
            ResultSet rs = stm.executeQuery();
            if(rs.next()){
                resultQID = rs.getInt(1);
            }else{
                JOptionPane.showMessageDialog(null, "Funcionario com esse ID não existe!");
                return;
            }
            sqlAlt = "UPDATE Vendas SET CPF = ? where ID = ?";
            PreparedStatement stmAlt = con.prepareStatement(sqlAlt);
            
            stmAlt.setString(1, CPF);
            stmAlt.setInt(2, resultQID);
            int rsAlt = stmAlt.executeUpdate();
            if(rsAlt > 0){
                System.out.println("CPF inserido");
            }
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro! " + e);
        }
        
    }
}
