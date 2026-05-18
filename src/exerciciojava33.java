import java.util.Scanner;
public class exerciciojava33 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int[] num = new int[5];
        System.out.println("digite os numero: ");
        for (int i = 0; i < num.length; i++) {
           num[i] = teclado.nextInt();
        }
        for (int i = num.length - 1; i>=0; i--)  {
        System.out.println(num[i]);

        }

    }
}
