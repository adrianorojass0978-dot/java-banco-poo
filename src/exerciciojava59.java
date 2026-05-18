import java.util.Scanner;
public class exerciciojava59 {
    static Scanner teclado = new Scanner(System.in);
    static double multiplicar(double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("digite o primeiro numero: ");
        double a = teclado.nextDouble();
        System.out.println("digite o segundo numero: ");
        double b = teclado.nextDouble();
        System.out.println(" a multiplicação entre esses dois numeros é: " + multiplicar(a,b));

    }
    }



