package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Retangulo;

public class RetanguloTest01 {
    public static void main(String[] args) {
        Retangulo retangulo = new Retangulo();
        retangulo.altura = 12.5;
        retangulo.largura = 13.5;


        System.out.println("ALTURA: " + retangulo.altura + "\nLARGURA: " + retangulo.largura);

        System.out.println("valor da area: ");

        System.out.println(retangulo.calculararea());

        System.out.println("valor do perimetro: ");

        System.out.println(retangulo.calcularPerimetro());
    }
}
