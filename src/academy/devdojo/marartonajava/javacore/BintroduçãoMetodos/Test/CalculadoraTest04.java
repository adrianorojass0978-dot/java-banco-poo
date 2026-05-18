package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Calculadora;

public class CalculadoraTest04 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
            int numero1= 1;
            int numero2= 2;
            calculadora.alterAaDoisNumeros(numero1, numero2);
        System.out.println("dentro do CalculadoraTest04");
        System.out.println(numero1);
        System.out.println(numero2);
        }
    }
