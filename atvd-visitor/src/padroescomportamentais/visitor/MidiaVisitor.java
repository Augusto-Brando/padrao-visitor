package padroescomportamentais.visitor;

public class MidiaVisitor implements Visitor {

    public String exibir(Midia midia) {
        return midia.aceitar(this);
    }

    @Override
    public String exibirLivro(Livro livro) {
        return "Livro{" +
                "codigo=" + livro.getCodigo() +
                ", titulo='" + livro.getTitulo() + '\'' +
                ", editora=" + livro.getNomeEditora() +
                '}';
    }

    @Override
    public String exibirRevista(Revista revista) {
        return "Revista{" +
                "codigo=" + revista.getCodigo() +
                ", titulo='" + revista.getTitulo() + '\'' +
                ", edicao='" + revista.getEdicao() + '\'' +
                '}';
    }

    @Override
    public String exibirDVD(DVD dvd) {
        return "DVD{" +
                "codigo=" + dvd.getCodigo() +
                ", titulo='" + dvd.getTitulo() + '\'' +
                ", duracao=" + dvd.getDuracao() +
                '}';
    }
}