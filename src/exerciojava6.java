import java.util.Scanner;
public class exerciojava6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite seu salario: ");
        double sal = teclado.nextDouble();
        System.out.println("qual o valor do salario minimo? ");
        double salmin = teclado.nextDouble();
        double quant = sal / salmin;
        System.out.printf("seu salario atual é: R$%.2f\no salario minimo hoje em dia é em de torno: R$%.2f\ndito isso voçê recebe %.1f salarios minimo" , sal , salmin, quant);


    }
}
