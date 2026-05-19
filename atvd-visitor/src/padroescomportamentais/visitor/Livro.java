package padroescomportamentais.visitor;

public class Livro implements Midia {
    private int codigo;
    private String titulo;
    private Editora editora;

    public Livro(int codigo, String titulo, Editora editora) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.editora = editora;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getNomeEditora() {
        return this.editora.getNome();
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirLivro(this);
    }
}