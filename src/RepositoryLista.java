import java.util.ArrayList;
import java.util.List;

// Essa classe cria uma lista de livros e possue métodos que podem ser usados para obter informações, alterar, adicionar e apagar.
public class RepositoryLista implements Repository {

    private List<Livro> lista = new ArrayList<>();

// Esse metodo recebe um livro por parâmetro e adiciona ele à lista usando lista.add
    @Override
    public Livro cadastrarLivro(Livro livro) {
        lista.add(livro);
        return livro;
    }
//Cria uma lista nova, adiciona todos os itens da lista antiga dentro da nova e retorna essa nova lista.
    @Override
    public List<Livro> buscarTodos() {
        List<Livro> novaLista = new ArrayList<>();
        novaLista.addAll(lista);
        return novaLista;
    }
//Esse metodo altera um livro. Faz isso inicialmente usando o metodo deletarLivro que recebe o livro como parâmetro. Depois usa o metodo cadastrar livro que também recebe livro por parâmetro.
    @Override
    public boolean alterarLivro(Livro livro) {

        deletarLivro(livro.getId());
        cadastrarLivro(livro);
        return true;
    }
//Esse metodo remove um livro da lista. Faz isso da seguinte forma:
// recebe um id por parâmetro
// - cria uma variável nova chamada livro, vazia.
// - faz um laço onde l vai receber cada valor da lista
// - se o id passado por parâmetro for igual ao recebido pelo getId, a variável livro agora recebe o valor de l e o laço é interrompido.
// - livro agora tem um valor, que é o valor de l
// - abaixo tem outro if onde, se livro for diferente de null (vazio), ele executa o lista.remove e passa livro como parâmetro, removendo assim o item da lista.

    @Override
    public boolean deletarLivro(int id) {

        Livro livro = null;
        for(Livro l : lista){
            if(l.getId() == id){
                livro = l;
                break;
            }
        }
        if(livro != null){
            lista.remove(livro);
            return true;
        }
        return false;

    }
//Esse metodo busca um livro específico dentro da lista, faz isso da seguinte forma:
// - o metodo recebem um id por parâmetro
// - cria uma variável nova chamada livro, vazia.
// - faz um laço que tem uma variável chamada l e essa variável recebe o valor da cada item da lista a cada vez que o laço roda
// - no if, analisa-se se l (que está chamando outro metodo que retorna o id do livro quando foi cadastrado) possui o mesmo id que foi passado no parâmetro.
// - se possuir, ele atribui l à variável livro e em seguida interrompe o laço com break e retorna o livro.
// - se não, o laço continua até encontrar um id que seja igual.

    @Override
    public Livro buscarPorId(int id) {
        Livro livro = null;
        for(Livro l : lista){
            if(l.getId() == id){
                livro = l;
                break;
            }
        }
        return livro;
    }
}
