import java.util.Scanner;
public class exerciciojava8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite um numero: ");
        int num = teclado.nextInt();
        for(int i = num; i>=0; i--) {
            System.out.println(i);
        }

    }
}
