import java.util.Scanner;
public class exerciojava5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite um numero: ");
        int num = teclado.nextInt();
        int antecesor = num - 1;
        int sucessor = num + 1;
        System.out.println("o sucessor do numero " + num + "\né: " + sucessor + "\ne o antecessor é: " + antecesor);

    }
}
