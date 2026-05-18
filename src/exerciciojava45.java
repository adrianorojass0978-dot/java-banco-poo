import java.util.Scanner;

public class exerciciojava45 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] valor = new int[5];
        for (int i = 0; i < valor.length; i++) {
            System.out.print("Digite um número: ");
            valor[i] = teclado.nextInt();
        }
        for (int i = 0, j = valor.length - 1; i < j; i++, j--) {
            int temp = valor[i];
            valor[i] = valor[j];
            valor[j] = temp;
        }
        System.out.print("Array invertido: ");
        for (int i = 0; i < valor.length; i++) {
            System.out.print(valor[i] + " ");
        }
    }
}