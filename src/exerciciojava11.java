import java.util.Scanner;
public class exerciciojava11 {
    public static void main(String[] args) {
        System.out.println("TABUADA PERSONALIZADA: ");
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite um numero: ");
        int num = teclado.nextInt();
        int resultado = 0;
        for (int i = 1; i <=10; i++) {
            resultado = num * i;
            System.out.println(num + "x" + i + "=" + resultado);




        }
    }
}
