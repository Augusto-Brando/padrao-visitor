package padroescomportamentais.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteUnitarioVisitor {

    @Test
    public void testExibirLivro() {
        Editora editora = new Editora("Companhia das Letras");
        Livro livro = new Livro(1, "Dom Casmurro", editora);
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = visitor.exibir(livro);
        assertTrue(resultado.contains("Livro{"));
        assertTrue(resultado.contains("codigo=1"));
        assertTrue(resultado.contains("Dom Casmurro"));
        assertTrue(resultado.contains("Companhia das Letras"));
    }

    @Test
    public void testExibirRevista() {
        Revista revista = new Revista(2, "Veja", "Edicao 100");
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = visitor.exibir(revista);
        assertTrue(resultado.contains("Revista{"));
        assertTrue(resultado.contains("codigo=2"));
        assertTrue(resultado.contains("Veja"));
        assertTrue(resultado.contains("Edicao 100"));
    }

    @Test
    public void testExibirDVD() {
        DVD dvd = new DVD(3, "Matrix", 136.5f);
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = visitor.exibir(dvd);
        assertTrue(resultado.contains("DVD{"));
        assertTrue(resultado.contains("codigo=3"));
        assertTrue(resultado.contains("Matrix"));
        assertTrue(resultado.contains("136.5"));
    }

    @Test
    public void testAceitarVisitorLivro() {
        Editora editora = new Editora("Intrinseca");
        Livro livro = new Livro(10, "1984", editora);
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = livro.aceitar(visitor);
        assertTrue(resultado.contains("1984"));
    }

    @Test
    public void testAceitarVisitorRevista() {
        Revista revista = new Revista(20, "Galileu", "Edicao 50");
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = revista.aceitar(visitor);
        assertTrue(resultado.contains("Galileu"));
    }

    @Test
    public void testAceitarVisitorDVD() {
        DVD dvd = new DVD(30, "Interestelar", 169.0f);
        MidiaVisitor visitor = new MidiaVisitor();
        String resultado = dvd.aceitar(visitor);
        assertTrue(resultado.contains("Interestelar"));
    }
}