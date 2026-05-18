package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Calculatora;

public class CalculatoraTest {
    public static void main(String[] args) {
        Calculatora.Calculadora calculadora = new Calculatora.Calculadora();
        System.out.println(calculadora.somar(4,6));
        System.out.println(calculadora.subtrair(15,9));
        System.out.println(calculadora.multiplicar(5,9));
        System.out.println(calculadora.dividir(5,0));
    }
}
