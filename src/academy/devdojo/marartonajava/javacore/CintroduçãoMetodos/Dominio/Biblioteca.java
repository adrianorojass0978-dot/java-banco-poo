package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    public void adicionarLivro (Livro livro) {
        livros.add(livro);
    }
    public void Listarlivro () {
        for (int i = 0; i < livros.size(); i++) {
            livros.get(i).exibirinfo();
        }
    }
}
