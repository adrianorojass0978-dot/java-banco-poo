import java.util.Scanner;
public class exerciciojava23 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite os tres numeros: ");
        int num1 = teclado.nextInt();
        int num2= teclado.nextInt();
        int num3 = teclado.nextInt();
        if (num1 > num2 && num1 > num3) {
            System.out.println("num 1 e maior que todos os outros 2" );
        }
        else if (num2 > num1 && num2 > num3) {
            System.out.println("o numero maior é num 2");
        }
        else {
            System.out.println("o numero maior é num 3");
        }
    }
}
