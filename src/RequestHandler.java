import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


// Recebe as requisições que iniciam com / e responde elas. Tudo que começa com / é um caminho e é essa classe que verifica que caminho é esse e que resposta deve dar.
// Envia as respostas de acordo com o que o caminho manda responder.
public class RequestHandler implements HttpHandler {

//Esse metodo é usado para processar requisições http e manipular o que foi processado da requisição.
//O exchange é usado para devolver uma resposta para a requisição.
//Cria uma variável do tipo String chamada response e uma variável do tipo int chamada codigoResposta, nelas vão a resposta e o código da resposta.
//verifica se o metodo que requisitou é do tipo GET
//verifica se o caminho da URI da request é igual ao que está sendo passado entre os parêteses.
//response receberá a resposta String para devolver à requisição e codigoResposta receberá o código da resposta
//verifica de o caminho da URI da request é igual ao que fopi passado entre os parênteses.
//Para usar os metodos da classe RepositoryBanco eu crio um objeto dessa classe.
//Criei uma variável do tipo lista de livro e atribuo à ela, o metodo buscarTodos (que é da classe Repos....Banco)
//Para usar o metodo da classe ConversorLivro, eu crio o objeto da classe.
//Crio uma variável do tipo String e atribuo à ela o metodo serializarLista e passo no parâmetro qual lista quero que seja serializada.
//Faço a resposta ser a minha variável json que já está com tudo atribuído
//meu código de resposta será esse
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try {

            String response = "";
            int codigoResposta = 404;

            if( exchange.getRequestMethod().equals("GET")){

                if(exchange.getRequestURI().getPath().equals("/livros/buscar-todos")){
                    ResponseDTO dto = handleRequestBuscarTodos(exchange);
                    response = dto.getResponse();
                    codigoResposta = dto.getCodigoResposta();

                }

                if(exchange.getRequestURI().getPath().equals("/livros/buscar")){
                    ResponseDTO dto = handleRequestBuscar(exchange);
                    response = dto.getResponse();
                    codigoResposta = dto.getCodigoResposta();
                }

            }
            if(exchange.getRequestMethod().equals("DELETE")){
                if(exchange.getRequestURI().getPath().equals("/livros/deletar")){
                    ResponseDTO dto = handleRequestDeletar(exchange);
                    response = dto.getResponse();
                    codigoResposta = dto.getCodigoResposta();
                }
            }

            if(exchange.getRequestMethod().equals("POST")){
                if(exchange.getRequestURI().getPath().equals("/livros/salvar")){
                    ResponseDTO dto = handleRequestSalvar(exchange);
                    response = dto.getResponse();
                    codigoResposta = dto.getCodigoResposta();
                }
            }

            if(exchange.getRequestMethod().equals("PUT")){
                if(exchange.getRequestURI().getPath().equals("/livros/alterar")){
                    //
                    ResponseDTO dto = handleRequestAlterar(exchange);
                    response = dto.getResponse();
                    codigoResposta = dto.getCodigoResposta();

                }

            }

            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(codigoResposta, bytes.length);

            OutputStream os = exchange.getResponseBody();

            os.write(bytes);

            os.close();

        } catch (Exception e) {
            e.printStackTrace();
            String response = "ocorreu um erro nao previsto";
            int codigoResposta = 500;

            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(codigoResposta, bytes.length);

            OutputStream os = exchange.getResponseBody();

            os.write(bytes);

            os.close();
        }
    }

    private ResponseDTO handleRequestAlterar(HttpExchange exchange) throws IOException {
        ResponseDTO dto = new ResponseDTO();
        String query = exchange.getRequestURI().getQuery();

        if(query == null){
            dto.setResponse("Parametro id nao encontrado");
            dto.setCodigoResposta(400);
        }
        else if(!query.startsWith("id=")){
            dto.setResponse("Obrigatorio informar id");
            dto.setCodigoResposta(400);
        }
        else{
            String idString = query.substring(3);
            int id = Integer.parseInt(idString);
            String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8);
            ConversorLivro cl = new ConversorLivro();
            RepositoryBanco rb = new RepositoryBanco();
            Livro livro = cl.desserializar(body);
            livro.setId(id);
            boolean livroAlterado = rb.alterarLivro(livro);
            if(livroAlterado){
                dto.setResponse("Livro alterado com sucesso");
                dto.setCodigoResposta(200);
            }
            else{
                dto.setResponse("Nao foi possivel alterar");
                dto.setCodigoResposta(404);
            }

        }
        return dto;
    }

    private ResponseDTO handleRequestSalvar(HttpExchange exchange) throws IOException {
        ResponseDTO dto = new ResponseDTO();
        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );
        ConversorLivro cl = new ConversorLivro();
        RepositoryBanco rb = new RepositoryBanco();
        Livro novoLivro = cl.desserializar(body);
        rb.cadastrarLivro(novoLivro);


        dto.setResponse("Dados salvos com sucesso!");
        dto.setCodigoResposta(200);

        return dto;
    }


    private ResponseDTO handleRequestDeletar(HttpExchange exchange) throws IOException {
        ResponseDTO dto = new ResponseDTO();
        String query = exchange.getRequestURI().getQuery();
        if(query == null){
            dto.setResponse("Parametro id nao encontrado");
            dto.setCodigoResposta(400);
        }
        else if (!query.startsWith("id=")) {
            dto.setResponse("Obrigatorio informar o id");
            dto.setCodigoResposta(400);
        }
        else{
            String idString = query.substring(3);
            int id = Integer.parseInt(idString);
            RepositoryBanco rb = new RepositoryBanco();
            boolean encontrado = rb.deletarLivro(id);
            if(encontrado){
                dto.setResponse("O livro foi apagado");
                dto.setCodigoResposta(200);
            }
            else{
                dto.setResponse("O livro nao foi encontrado");
                dto.setCodigoResposta(404);
            }
        }
        return dto;

    }

    private ResponseDTO handleRequestBuscar(HttpExchange exchange){
        ResponseDTO dto = new ResponseDTO();
        String query = exchange.getRequestURI().getQuery();
        System.out.println(query);
        if(query == null){
            dto.setResponse("Parametro id nao encontrado");
            dto.setCodigoResposta(400);
        } else if (!query.startsWith("id=")) {
            dto.setResponse("Obrigatorio informar o id");
            dto.setCodigoResposta(400);

        }
        else {
            String idString = query.substring(3);
            int id = Integer.parseInt(idString);
            RepositoryBanco rb = new RepositoryBanco();
            Livro livro = rb.buscarPorId(id);
            if(livro == null){
                dto.setResponse("Livro nao encontrado");
                dto.setCodigoResposta(404);
            }
            else {
                ConversorLivro cl = new ConversorLivro();
                String json = cl.serializar(livro);
                dto.setResponse(json);
                dto.setCodigoResposta(200);
            }
        }
        return dto;
    }


    private ResponseDTO handleRequestBuscarTodos(HttpExchange exchange){
        ResponseDTO dto = new ResponseDTO();
        RepositoryBanco rb = new RepositoryBanco();
        List<Livro> lista = rb.buscarTodos();
        ConversorLivro cl = new ConversorLivro();
        String json = cl.serializarLista(lista);
        dto.setResponse(json);
        dto.setCodigoResposta(200);

        return dto;
    }

}
