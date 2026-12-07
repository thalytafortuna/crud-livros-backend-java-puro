import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//Essa classe tem os metodos que servem para cadastrar, buscar, alterar e deletar um livro e também faz a conexão com o banco de dados.
public class RepositoryBanco implements Repository{

//Esse metodo cadastra livros.
//Recebe um livro por parâmetro.
//Cria uma String chamada sql que recebe instruções no formato SQL.
//Insere os valores dos atributos do livro usando os getters.
//Cria uma variável chamada stmt, vazia.
//Cria uma variável chamada conn que recebe o metodo que faz a conexão com o banco de dados.
//No try, atribui a variável stmt a conexão da variável conn e um metodo createStatement que é o objeto que envia as instruções para o bando de dados.
//Atribui à variável stmt um metodo executeUpdate, que recebe a sql por parâmetro e vai executar ela no banco de dados.
    @Override
    public Livro cadastrarLivro(Livro livro) {

        String sql = "INSERT INTO livros (titulo, numero_de_paginas, genero) VALUES " +
                "('"+ livro.getTitulo() + "', " + livro.getPaginas() +", '" + livro.getGenero()+ "')";


        Statement stmt = null;

        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();

            stmt.executeUpdate(sql);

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
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
        return livro;
    }

//Esse metodo busca todos os livros dentro da lista.
//Cria uma lista de livros.
//Cria uma variável chamada stmt, vazia.
//Cria uma variável chamada rs, vazia.
//Cria uma variável chamda conn, com o metodo getConnection que faz a conexão no banco de dados (metodo privado da classe).
//No try, a variavel stmt recebe um creatStatement, que é o objeto que vai enviar intruções para o banco de dados.
//A variável stmt com o metodo execute vai executar o SQL que foi passado no parâmetro, que vai gerar um ResultSet, o qual será atribuído a variável rs.
//No while, rs.next vai apontar para a próxima linha, se houver, a variável rs vai "pegar" os resultados como está na lista abaixo, id, titulo, genero, numero de páginas...
//Depois vai criar um objeto livro do tipo Livro e atribuir todos os resultados que o banco de dados respondeu. Faz isso usando os metodoes setters.
    @Override
    public List<Livro> buscarTodos() {
        List<Livro> lista = new ArrayList<>();
        Statement stmt = null;
        ResultSet rs = null;
        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();


            if (stmt.execute("SELECT * FROM livros")) {
                rs = stmt.getResultSet();
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String titulo = rs.getString("titulo");
                    String genero = rs.getString("genero");
                    int nPaginas = rs.getInt("numero_de_paginas");

                    Livro livro = new Livro();
                    livro.setId(id);
                    livro.setTitulo(titulo);
                    livro.setPaginas(nPaginas);
                    livro.setGenero(genero);
                    lista.add(livro);
                }
        }

        }
        catch (SQLException ex){
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
        finally {

            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException sqlEx) { } // ignore

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException sqlEx) { } // ignore

                stmt = null;
            }
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
        return lista;
    }

//Esse metodo serve para alterar os dados de um livro. Ele recebe um livro por parâmetro.
//Cria uma variável do tipo String chamada sql que recebe instruções no formato sql para enviar para o banco de dados.
// Cria a variável stmt do tipo Statement vazia.
// Cria a variável conn qdo tipo Connection que recebe getConnection (metodo privado dessa classe).
//Dentro do try, atribui-se à variavel stmt a conn com o metodo createStatement, que cria um objeto que envia as instruções SQL para o banco.
//Em seguida, com os dados já atribuidos à stmt, adiciona-se a ela então o metodo executeUpdate, que vai executar o sql no banco de dados. O sql é passado por parâmetro.
    @Override
    public boolean alterarLivro(Livro livro) {

        String sql = "update livros set numero_de_paginas = " + livro.getPaginas()
                + ", titulo = '" + livro.getTitulo()
                + "', genero = '" + livro.getGenero()
                + "'  where id = " + livro.getId();


        Statement stmt = null;

        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();

            int alteradas = stmt.executeUpdate(sql);
            if(alteradas > 0){
                return true;
            }
            else{
                return false;
            }
        }

// Caso o try dê erro, o catch exibe mensagens de erro e o programa continua executando.
        catch (SQLException ex){
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
            return false;
        }

// Executa independente do try e do catch.
// se o stmt não for null, executa o stmt.close, que serve para fechar o Statement.
// se o conn não for null, executa o conn.close para fechar a conexão com o banco de dados.
        finally {

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException sqlEx) { } // ignore

                stmt = null;
            }
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }

    }


//Esse metodo recebe um id como parâmetro, e usa esse id para deletar o livro que o corresponder.
//Cria uma variável do tipo String chamada sql que recebe uma instrução para o Banco de dados, nesse caso, a intrução é de delete.
//Junto da intrução é recebido um id, que foi anteriormente passado no parâmetro.
//Cria uma variável do tipo Statement vazia.
//Cria uma variável conn do tipo Connection que recebe o metodo getConnection (metodo privado, o da própria classe).
//No try, atribui-se à variável stmt a variável conn com o metodo createStatement (esse metodo cria um objeto Statement para que ele envie instruções SQL para o banco de dados)
//Agora com a variável stmt tendo esse valor atribuido, usa-se stmt com o metodo executeUpdate que recebe por parâmetro a variável sql e executa as suas informações no banco de dados
//Nesse caso, deletar um livro usando seu id.
    @Override
    public boolean deletarLivro(int id) {

        String sql = "Delete from livros where id = " + id;
        int linhasAfetadas = 0;

        Statement stmt = null;

        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();

            linhasAfetadas = stmt.executeUpdate(sql);

            return linhasAfetadas > 0;
        }
        catch (SQLException ex){
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
            return false;
        }
        finally {


            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException sqlEx) { } // ignore

                stmt = null;
            }
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }

    }


//Esse metodo busca um livro dentro da lista de acordo com o id passado no parâmetro.
//Cria uma variável do tipo Livro chamada livro, vazia.
//Cria uma variável do tipo Statement chamada stmt, vazia.
//Cria uma variável do tipo ResultSet chamada rs, vazia.
//Cria uma variável do tipo Connection chamda conn que recebe um getConnection (metodo privado dessa classe), responsável por fazer a conexão com o banco de dados.
// No try a variável stmt recebe a variavel conn juntamente com o meteodo createStatement, que vai criar  o objeto que leva as informações para o banco de dados.
//no if, a variável stmt recebe o metodo execute, que recebe por parâmetro as instruções em formato SQL, que nesse caso está:
// selecionando a pasta livros, onde o id seja igual ao que foi enviado por parâmetro. Depois, atribui-se à variável rs a variavel stmt com o metodo que "pega" o resultado encontrado, caso tenha.
//Em seguida, no if a variável rs usa o metodo next, que vai apontar para a proxíma linha,onde as informações do livro correspondente ao id está.
// Nesse momento, a variável rs vai pegar todos os dados da linha na tabela com os metodos getters. Depois vai colocar todos os dados no objeto livro através dos metodos setters.
    @Override
    public Livro buscarPorId(int id) {
        Livro livro = null;
        Statement stmt = null;
        ResultSet rs = null;
        Connection conn = getConnection();
        try {
            stmt = conn.createStatement();


            if (stmt.execute("SELECT * FROM livros where id = " + id)) {
                rs = stmt.getResultSet();
            }
            if(rs.next()){
                int idLivro = rs.getInt("id");
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int nPaginas = rs.getInt("numero_de_paginas");

                livro = new Livro();
                livro.setId(idLivro);
                livro.setTitulo(titulo);
                livro.setPaginas(nPaginas);
                livro.setGenero(genero);

            }


        }
        catch (SQLException ex){
            // handle any errors
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
        finally {

            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException sqlEx) { } // ignore

                rs = null;
            }

            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException sqlEx) { } // ignore

                stmt = null;
            }
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
        return livro;

    }


//Esse metodo é usado para fazer a conexão do programa com o banco de dados
//Cria uma variável do tipo Connection chamda conn vazia.
//O try faz essa variável receber a classe DriverManager com o metodo getConnection para que se receba por parâmetro os dados necessários para fazer a conexão com o banco de dados
//Esses parâmetros são: url, user e password.
//Esses dados agora ficam atribuídos na variável conn e ela é retornada no final.
//No catch, caso o try não funcione, serão exibidas algunas mensagens na tela e retornará null.

    private Connection getConnection(){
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


}
