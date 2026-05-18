package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Produto;

public class ProdutoTest01 {
    public static void main(String[] args) {

        Produto produto01 = new Produto();
        Produto produto02 = new Produto();
        produto01.nome = "arroz";
        produto01.preço = 10.99;
        produto01.quantidade = 3;


        produto02.nome = "feijão";
        produto02.preço = 11.95;
        produto02.quantidade = 5;

        produto01.exibirinfo();


        System.out.println("================================================================================================================================");

        produto02.exibirinfo();
    }

}
