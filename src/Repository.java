import java.util.List;

public interface Repository {

    public Livro cadastrarLivro(Livro livro);

    public List<Livro> buscarTodos();

    public boolean alterarLivro(Livro livro);

    public boolean deletarLivro(int id);

    public Livro buscarPorId(int id);
}
