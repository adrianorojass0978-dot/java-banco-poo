import java.util.Scanner;
public class exerciciojava12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("quantos numero voçê quer digitar? ");
        int quant = teclado.nextInt();
        int soma = 0;
        for (int i = 1; i<= quant; i++) {
            System.out.print("digite o numero " + i + ": ");
            int num = teclado.nextInt();
            soma = soma + num;
        }
            System.out.println("\nsoma final dos numeros digitados é: " + soma);


    }
}
