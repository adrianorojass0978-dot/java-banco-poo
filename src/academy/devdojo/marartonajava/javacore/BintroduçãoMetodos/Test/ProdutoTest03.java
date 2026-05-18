package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Produto03;

public class ProdutoTest03 {
    public static void main(String[] args) {
        Produto03 produto03 = new Produto03("arroz", 14.69, 5);
        System.out.println(produto03.valortotal());
    }
}
