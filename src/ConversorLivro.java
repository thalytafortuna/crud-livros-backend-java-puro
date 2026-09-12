import java.util.List;

public class ConversorLivro {

    /*         esse metodo usa o StringBuilder para poder adicionar parâmetros de qualquer tipo e ele
               converter para String, assim facilita na hora de adicionar os parâmetros e não precisar fazer conversões.
               Além disso essa classe está retornando um json, e um json usa apenas texto */

    //todo: fazer tal coisas

    public String serializar(Livro livro){

        String json;

        StringBuilder sb = new StringBuilder();
        sb.append("{\"titulo\": \"");
        sb.append(livro.getTitulo());
        sb.append("\", \"genero\":\"");
        sb.append(livro.getGenero());
        sb.append("\", \"paginas\": ");
        sb.append(livro.getPaginas());
        sb.append(", \"id\": ");
        sb.append(livro.getId());
        sb.append("}");

        json = sb.toString();

        return json;
    }

// Esta classe serve para converter um json em objeto.

// Depois é criado o array campos, onde tem um json.split, que fragmenta as partes de acordo com o parâmetro passado, nesse caso foi a vírgula, então o json é divido ontem há vírgulas.
//
    public Livro desserializar(String json){
        json = json.replaceAll("\n","");
        json = json.replaceAll("\t","");
        Livro livro = new Livro();
// O json.replace serve para substituir algo na string do json. No target é passado o que você quer mudar, no replacement é passado o que é pra colocar no lugar.
        json = json.replace("{", "");

        json = json.replace("}" , "");

        json = json.replace("\"", "");

//Aqui foi criado o array campos, onde tem um json.split, que fragmenta as partes de acordo com o parâmetro passado, nesse caso foi a vírgula, então o json é divido onde há vírgulas.
        String[] campos = json.split(",");

// Nesse for, cada parte do array campos vai para a variável campo.
//Depois outro array é criado, onde partes recebe uma fragmentação pelo campo.split e o parâmetro diz para dividir onde houver dois pontos
// Agora cria-se duas variáveis: chave e valor. Onde chave está na posição 0 do array partes e valor está na posição 1 do array partes.
//Agora o for começa a rodar e passa pelo if. Esse if verifica cada chave e o seu valor respectivo. Cada vez que o for termina, ele começa no proximo conjunto de partes, decidido pelas posições do array.
// Retorna o objeto livro.

        for(String campo : campos){
            String[] partes = campo.split(":");
            String chave = partes[0].trim();
            String valor = partes[1].trim();

            if(chave.equals("titulo")){
                livro.setTitulo(valor);
            }
            else if(chave.equals("genero")){
                livro.setGenero(valor);
            }
            else if(chave.equals("paginas")){
                int paginas = Integer.parseInt(valor);
                livro.setPaginas(paginas);
            }
            else if(chave.equals("id")){
                livro.setId(Integer.parseInt(valor));
            }
        }
        return livro;
    }

    /**
     * Esse metodo recebe uma lista de livros e serializa em json.
     * @param lista ´recebe a lista de livros que serão serializados
     * @return retorna um json que representa a lista de livros que foi recebida.
     */
    public String serializarLista(List<Livro> lista){
        //Cria uma String json que inicia com um colchete pois vai receber uma lista.
        String json = "[";

        //para cada livro da lista, será aplicado o json do metodo serializar, que modifica o objeto livro para json.
        // Se o livro não for o último da lista, será aplicada uma vírgula no json. Se for o ultimo livro, o colchete será fechado.
        // Então o for termina e o metodo retornará o json que representa a lista.
        for(Livro livro : lista){
            json = json + serializar(livro);

            if(livro != lista.getLast()){
                json = json + ",";
            }

        }
        json = json + "]";

        return json;
    }


}
