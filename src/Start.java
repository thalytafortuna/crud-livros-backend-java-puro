import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Executors;

public class Start {

    public static void main(String[] args) throws IOException {

        String[] vetor = {"Thalyta", "Pires", "Fortuna"};


        for(String valor : vetor){
            System.out.println(valor);
        }
        iniciarServer(9000, "/", 2);

    }

    /**
     * Esse metodo serve para iniciar o servidor e ela tem um throws IOException para sinalizar caso algo dê errado.
     * Implementa HttpServer que é uma classe que vincula o endereço IP com o servidor. Depois eu crio o objeto InetSocketAddress que recebe
     * por parâmetro, o número da porta que escutará as requisições para rodar o programa.
     *
     * @param porta indica a porta que será ouvida pelo servidor
     * @param path indica o caminho inicial que será tratado de cada requisição
     * @param nThreads indica a quantidade de Threads que trabalharão processando as requisições.
     * @throws IOException
     */
    public static void iniciarServer(int porta, String path, int nThreads) throws IOException {
        HttpServer server = HttpServer.create(
                new InetSocketAddress(porta),
                0
        );

        server.createContext(path, new RequestHandler());

        server.setExecutor(
                Executors.newFixedThreadPool(nThreads)
        );
 
        server.start();

        System.out.println("Servidor iniciado");
    }


    public static void iniciarMenu(){
        Repository repository = new RepositoryBanco();
        int opcao = -1;
        int id = 1;
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("O que deseja fazer?");
            System.out.println("1- Cadastrar um livro");
            System.out.println("2- Listar todos os livros");
            System.out.println("3- Alterar um livro");
            System.out.println("4- Apagar um livro");
            System.out.println("0- Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();
            if(opcao == 0){
                System.out.println("Obrigada por usar nosso sistema!");
                break;
            }
            if(opcao == 1){
                System.out.println("Qual o título do livro?");
                String titulo = scanner.nextLine();
                System.out.println("Qual o gênero?");
                String genero = scanner.nextLine();
                System.out.println("Qual o número de páginas?");
                int paginas = scanner.nextInt();
                scanner.nextLine();
                Livro livro = new Livro();
                livro.setTitulo(titulo);
                livro.setPaginas(paginas);
                livro.setGenero(genero);
                livro.setId(id);
                id = id + 1;
                repository.cadastrarLivro(livro);
                System.out.println("Livro cadastrado com sucesso: ");
                System.out.println(livro);
            }
            if(opcao == 2){
                List<Livro> lista = repository.buscarTodos();
                if(lista.isEmpty()){
                    System.out.println("Nenhum livro encontrado!");
                }
                for(Livro l : lista){
                    System.out.println(l);
                }
            }
            if(opcao == 3){
                System.out.println("Qual o ID do livro?");
                int idAlteracao = scanner.nextInt();
                scanner.nextLine();
                Livro livroAlteracao = repository.buscarPorId(idAlteracao);
                if(livroAlteracao == null){
                    System.out.println("Livro não encontrado!");
                }
                else{
                    System.out.println(livroAlteracao);
                    System.out.println("O que gostaria de alterar?");
                    System.out.println("1- Título");
                    System.out.println("2- Gênero");
                    System.out.println("3- Número de páginas");
                    int opcaoAlteracao = scanner.nextInt();
                    scanner.nextLine();
                    if(opcaoAlteracao == 1){
                        System.out.println("Informe o novo título: ");
                        String novoTitulo = scanner.nextLine();
                        livroAlteracao.setTitulo(novoTitulo);
                        repository.alterarLivro(livroAlteracao);
                    }
                    if(opcaoAlteracao == 2){
                        System.out.println("Informe o novo gênero: ");
                        String novoGenero = scanner.nextLine();
                        livroAlteracao.setGenero(novoGenero);
                        repository.alterarLivro(livroAlteracao);
                    }
                    if(opcaoAlteracao == 3){
                        System.out.println("Informe o novo número de páginas: ");
                        int novoNPaginas = scanner.nextInt();
                        scanner.nextLine();
                        livroAlteracao.setPaginas(novoNPaginas);
                        repository.alterarLivro(livroAlteracao);
                    }
                    System.out.println("Livro alterado com sucesso!");
                    System.out.println(livroAlteracao);
                }


            }
            if(opcao == 4){
                System.out.println("Qual o ID do livro que deseja apagar?");
                int idDeletar = scanner.nextInt();
                scanner.nextLine();
                Livro livroDeletar = repository.buscarPorId(idDeletar);
                if(livroDeletar == null){
                    System.out.println("Livro não encontrado");
                }
                else{
                    repository.deletarLivro(idDeletar);
                    System.out.println("Livro apagado com sucesso!");
                }
            }

        }
        scanner.close();
    }


}
