package padroescomportamentais.visitor;

public class DVD implements Midia {
    private int codigo;
    private String titulo;
    private float duracao;

    public DVD(int codigo, String titulo, float duracao) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public float getDuracao() {
        return duracao;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirDVD(this);
    }
}