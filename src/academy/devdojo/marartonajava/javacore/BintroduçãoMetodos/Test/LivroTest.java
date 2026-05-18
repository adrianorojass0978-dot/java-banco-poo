package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Livro;

public class LivroTest {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "os segredos da mente milionaria";
        livro.autor = "T. Harv Eker";
        livro.preço = 59.90;
        livro.numerosdepaginas = 102;

        livro.exibirinfo();
    }
}
