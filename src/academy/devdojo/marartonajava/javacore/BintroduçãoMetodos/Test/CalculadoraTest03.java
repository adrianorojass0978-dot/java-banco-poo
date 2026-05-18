package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Calculadora;

public class CalculadoraTest03 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        System.out.println(calculadora.divideDoisNumeros(20, 20));
        System.out.println("==========================================");
        calculadora.divideDoisNumeros2(20, 2);
        System.out.println(calculadora.divideDoisNumeros2(20, 0));

    }
}
