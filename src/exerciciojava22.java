import java.util.Scanner;
public class exerciciojava22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite um numero: ");
        int num = teclado.nextInt();
        if (num % 2 == 0) {
            System.out.println("PAR! divisivel por dois");
        } else {
            System.out.println("IMPAR! nao e divisivel por dois");
        }
    }
}
