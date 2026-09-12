

// A classe Livro serve para dizer que atributos um livro pode ter e tem os métodos onde poderão ser recebidos por parâmetro os valores de cada atributo

public class Livro {

    private int id;
    private String titulo;
    private int paginas;
    private String genero;


    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
       this.titulo = titulo;
    }

    public int getPaginas(){
        return paginas;
    }

    public void setPaginas(int paginas){
        this.paginas = paginas;
    }

    public String getGenero(){
        return genero;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--------------------------\n");
        sb.append("ID: ");
        sb.append(id);
        sb.append("\n");
        sb.append("Título: ");
        sb.append(titulo);
        sb.append("\n");
        sb.append("Gênero: ");
        sb.append(genero);
        sb.append("\n");
        sb.append("Número de páginas: ");
        sb.append(paginas);
        sb.append("\n");
        sb.append("--------------------------\n");

        return sb.toString();
    }
}

