package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Calculadora {

    public void somaDoisNumeros() {
        System.out.println(10 + 10);
    }

    public void subtraiDoisNumeros() {
        System.out.println(20 - 10);
    }

    public void multiplicarDoisNumeros(int num1, int num2, int num3) {
        System.out.println(num1 * num2 / num3);
    }

    public double divideDoisNumeros(double num1, double num2) {
        return num1 / num2;
    }
    public double divideDoisNumeros2(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("não é divisível por zero!");
            return 0; // ← retorna 0 se divisão por zero
        } else {
            return num1 / num2; // ← retorna a divisão
        }
    }
    public void alterAaDoisNumeros (int num1, int num2) {
        num1 = 99;
        num2 = 30;
        System.out.println("Dentro do alteraDoisNumeros");
        System.out.println("num1 " + num1);
        System.out.println("num2 " + num2);
    }
    public void somaAraay(int [] numeros) {
        int soma = 0;
        for (int i: numeros) {
            soma += i;
        }
        System.out.println(soma);
    }
    public  void somaVarArgs (int... numeros) {
        int soma = 0;
        for (int i: numeros){
            soma += i;
        }
        System.out.println(soma);
    }

    }
