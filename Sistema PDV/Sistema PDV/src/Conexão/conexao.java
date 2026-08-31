package Conexão;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class conexao {

    public static Connection con = null;

    public static void conectar() {
        String servidor = "localhost:3306/";
        String usuario = "root";
        String senha = "";
        String banco = "sistema";

        System.out.println("Conectando...");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); //Carrega o nome completo da classe responsavel por definir como a aplicação será conectada ao bd
            con = DriverManager.getConnection("jdbc:mysql://" + servidor + banco, usuario, senha); //abre a conexão com o bd com base na url fornecida

            System.out.println("Conectado com sucesso!");

        } catch (ClassNotFoundException error1) {
            System.out.println("Classe não encontrada, adicione o driver nas bibliotecas.");
        } catch (SQLException error) {
            System.out.println("Ocorreu um erro no programa, entre em contato com o desenvolvedor e passe o seguinte erro: " + error);
            throw new RuntimeException(error);
        }

        
    }

    public static void desconectar() {
        try {
            con.close();
            con = null;
            System.out.println("conexao fechada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Houve um problema para fechar a conexão: " + e);
        }
    }
}
