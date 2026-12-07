import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TesteMySQL {
//Metodo necessário para registrar na jvm o driver de conexão com o MySQL
    public void registrarDriver(){
        try {

            Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            System.out.println("Deu erro");
            e.printStackTrace();
        }
    }
// Esse metodo cria uma cenexão com o banco. Usa o gerenciador de driver (DriverManager) e pede uma conexão (getConnection)
// O getConnection pede por parâmetro a url, usuario e senha. Joga esses dados para o objeto conn e retorna ele.
// Caso algo dê errado, exibe as mensagens de erro e retorna null.

    public Connection getConnection(){
        Connection conn = null;

        try {
            String mysqlUser = System.getenv("MYSQL_USER");
            String mysqlPassword = System.getenv("MYSQL_PASSWORD");
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/livros",
                    mysqlUser,
                    mysqlPassword
            );

            return conn;
        } catch (SQLException ex) {
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
            ex.printStackTrace();
            return null;
        }
    }
//Esse metodo modifica os dados dentro do banco. Faz isso usando a conexão recebida pelo metodo getConnection.
//A variavel stmt está craindo uma nova declaração que vai ser enviada e alterada dentro do banco.
// Eu crio a declaração que executa um update no banco e jogo o retorno para dentro de  "linhasAfetadas".
// Por fim escrevo na tela quais linhas foram "inseridas" (linhas que foram alteradas por update).
    public void testarQuery(){
        Statement stmt = null;
        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();

            int linhasAfetadas = stmt.executeUpdate(
                    "INSERT INTO livros (titulo, numero_de_paginas, genero) VALUES ('O Senhor dos Aneis', 320, 'Epico')"
            );

            System.out.println("Linhas inseridas: " + linhasAfetadas);
        }
        catch (SQLException ex){
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
        finally {


            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException sqlEx) { }

                stmt = null;
            }
        }
    }

}
