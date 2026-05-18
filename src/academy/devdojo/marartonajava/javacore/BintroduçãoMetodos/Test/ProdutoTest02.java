package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Produto02;

public class ProdutoTest02 {
    public static void main(String[] args) {
        Produto02 produto02 = new Produto02();
        produto02.setNome("ARROZ");
        produto02.setPreço(10.99);
        produto02.setQuantidade(4);

        System.out.println("produto: " + produto02.getNome());
        System.out.println("preço: " + produto02.getPreço());
        System.out.println("quantidade: " + produto02.getQuantidade());
    }
}
