import java.util.Scanner;
public class exerciojava7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digie um numero: ");
        int num = teclado.nextInt();
        for (int i = 0; i<=num; i+=5) {
            System.out.println(i);
        }
        }

    }
