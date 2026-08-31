package Classes;

import static Conexão.conexao.*;
import View.PDV.*;
import View.Login.CriarConta;
import static Conexão.conexao.conectar;
import java.io.Console;
import static java.lang.System.console;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CtrlAcesso {

    private Vendas ctrlvendas;
    private Produtos ctrlProdutos;
    private Funcionarios ctrlFuncionarios;
    private Fornecedores ctrlFornecedores;

    private CriarConta CrConta;
    private Vendas telaVendas;

    public CtrlAcesso() {
        
    }
     
    public void CtrlVendas(Vendas tela, String Email){
       String sql;
       try {
            sql = "select Cargo from funcionarios WHERE Email = ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Email);
            ResultSet result = stm.executeQuery();
            if (result.next()) {
                String Ver = result.getString("Cargo");
                if (Ver.equals("Operador")) {
                    tela.getBtnExcluir().setEnabled(false);
                    tela.getBtnEditar().setEnabled(false);
                    System.out.println("Nivel de acesso: OPERADOR");
                }else if(Ver.equals("Gerente")){
                    tela.getBtnEditar().setEnabled(false);
                    tela.getBtnExcluir().setEnabled(false);
                    System.out.println("Nivel de acesso: GERENTE");
                }else if(Ver.equals("Admin")){
                    System.out.println("Nivel de acesso: ADMIN");
                }
            }

        } catch (SQLException e) {

        }

    }
    public void CtrlForn(Fornecedores forn, String Email){
        conectar();
       String sql;
       try {
            sql = "select Cargo from funcionarios WHERE Email = ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Email);
            ResultSet result = stm.executeQuery();
            if (result.next()) {
                String Ver = result.getString("Cargo");
                if (Ver.equals("Operador")) {
                    forn.getBtnExcluir().setEnabled(false);
                    forn.getBtnInserir().setEnabled(false);
                    forn.getBtnEditar().setEnabled(false);
                    System.out.println("Nivel de acesso: OPERADOR");
                }else if(Ver.equals("Gerente")){
                    forn.getBtnEditar().setEnabled(false);
                    forn.getBtnExcluir().setEnabled(false);
                    System.out.println("Nivel de acesso: GERENTE");
                }else if(Ver.equals("Admin")){
                    System.out.println("Nivel de acesso: ADMIN");
                }
            }

        } catch (SQLException e) {

        }
    }
    public void CtrlFun(Funcionarios func, String Email){
        String sql;
        try {
            sql = "select Cargo from funcionarios WHERE Email = ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Email);
            ResultSet result = stm.executeQuery();
            if (result.next()) {
                String Ver = result.getString("Cargo");
                if (Ver.equals("Operador")) {
                    func.getBtnExcluir().setVisible(false);
                    func.getBtnEditar().setEnabled(false);
                    System.out.println("Nivel de acesso: OPERADOR");
                }else if(Ver.equals("Gerente")){
                    func.getBtnEditar().setEnabled(false);
                    func.getBtnExcluir().setEnabled(false);
                    System.out.println("Nivel de acesso: GERENTE");
                }else if(Ver.equals("Admin")){
                    System.out.println("Nivel de acesso: ADMIN");
                }
            }

        } catch (SQLException e) {

        }
    }
    public void CtrlProd(Produtos prod, String Email){
        String sql;
        try {
            sql = "select Cargo from funcionarios WHERE Email = ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, Email);
            ResultSet result = stm.executeQuery();
            if (result.next()) {
                String Ver = result.getString("Cargo");
                if (Ver.equals("Operador")) {
                    prod.getBtnExcluir().setEnabled(false);
                    prod.getBtnInserir().setEnabled(false);
                    prod.getBtnEditar().setEnabled(false);
                    System.out.println("Nivel de acesso: OPERADOR");
                }else if(Ver.equals("Gerente")){
                    prod.getBtnEditar().setEnabled(false);
                    prod.getBtnExcluir().setEnabled(false);
                    System.out.println("Nivel de acesso: GERENTE");
                }else if(Ver.equals("Admin")){
                    System.out.println("Nivel de acesso: ADMIN");
                }
            }

        } catch (SQLException e) {

        }
    }
    public static void Funcionarios(){
        try{
            String sql = "SELECT Email, Senha from funcionarios";
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
                while(rs.next()){
                    String Nome = rs.getString("Email");
                    String Senha = rs.getString("Senha");
                    System.out.println(Nome + " - " + Senha);
            }
            
           
        }catch(SQLException e){
            System.out.println(e);
        }
        
    }
}
