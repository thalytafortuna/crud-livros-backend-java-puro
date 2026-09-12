import java.util.List;

public interface Repository {

    Livro cadastrarLivro(Livro livro);

    List<Livro> buscarTodos();

    boolean alterarLivro(Livro livro);

    boolean deletarLivro(int id);

    Livro buscarPorId(int id);
}
