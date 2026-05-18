package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Triangulo;

public class TrianguloTest {
    public static void main(String[] args) {
        Triangulo triangulo = new Triangulo(15.5, 16.5, 10.5);
        System.out.println(triangulo.perimetro());
        System.out.println(triangulo.isequilatero());
    }
    }

