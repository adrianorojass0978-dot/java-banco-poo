import java.util.Scanner;
public class exerciciojava4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite qual a porcentagem da IPI: ");
        double ipi = teclado.nextDouble();
        System.out.println("qual o codigo da peça desejada? ");
        int codpeca1 = teclado.nextInt();
        System.out.println("qual o valor original da peça que eu escolhi? ");
        int valorpeca1 = teclado.nextInt();
        System.out.println("quantas peças vai o senhor vai levar? ");
        int quantpeca1 = teclado.nextInt();
        int total1 = valorpeca1 * quantpeca1;
        System.out.println("qual e o codigo da peça desejada? ");
        int codpeca2 = teclado.nextInt();
        System.out.println("valor original da segunda peça? ");
        int valorpeca2 = teclado.nextInt();
        System.out.println("quantas quantidade vai levar da peça escolhida? ");
        int quantpeca2 = teclado.nextInt();
        int total2 = valorpeca2 * quantpeca2;
        int subtotal = total1 + total2;
        double totalipi = subtotal * (ipi/100 + 1);
        System.out.println("Peça 1: ");
        System.out.println("Codigo: " + codpeca1);
        System.out.println("Valor Unitario: " + valorpeca1);
        System.out.println("Quantidade: " + quantpeca1);
        System.out.println("Valor Total: " + total1);

        System.out.println("Peça 2: ");
        System.out.println("Codigo: " + codpeca2);
        System.out.println("Valor unitario: " + valorpeca2);
        System.out.println("Quantidade: " + quantpeca2);
        System.out.println("Valor Total: " + total2);
        System.out.println("SubTotal das peças sem imposto aplicado: " + subtotal);
        System.out.println("Valor do IPI: " + ipi);
        System.out.println("Valor total com IPI aplicado: " + totalipi);




    }
}
