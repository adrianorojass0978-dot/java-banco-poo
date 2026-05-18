package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Biblioteca;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Livro;

public class BibliotecaTest {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Livro livro01 = new Livro("Mente Milionaria", "Adriano", 2026, 10.99);
        Livro livro02 = new Livro("Os segredos da mente milionaria", "T. harv", 1977,59.90);
        Livro livro03 = new Livro("Como virei dev pleno no Brasil com apenas 20 anos" , "Adriano rojas", 2026, 10.99);
        biblioteca.adicionarLivro(livro01);
        biblioteca.adicionarLivro(livro02);
        biblioteca.adicionarLivro(livro03);

        biblioteca.Listarlivro();


    }
}
