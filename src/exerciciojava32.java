import java.util.Scanner;
public class exerciciojava32 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] n = new int[5];
        int soma = 0;
        for (int i = 0; i < n.length; i++) {
            System.out.println("digite o numero " + (i + 1) + ": ");
            int num = teclado.nextInt();
            n[i] = num;
            soma += n[i];
        }
        double media = (double) soma / n.length;
        System.out.println("a soma dos numeros digitados é: " + soma);
        System.out.println("a media dos numeros é: " + media);
    }
}