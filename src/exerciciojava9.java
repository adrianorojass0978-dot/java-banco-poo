import java.util.Scanner;
public class exerciciojava9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite um numero: ");
        int num1 = teclado.nextInt();
        System.out.println("digite um segundo numero: ");
        int num2 = teclado.nextInt();
        int soma = 0;
        for(int i = 1; i<=num2; i++) {
            soma = soma + num1;
            System.out.println(soma);
        }
        }
    }

