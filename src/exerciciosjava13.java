import java.util.Scanner;
public class exerciciosjava13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite uma nota: ");
        double nota = teclado.nextDouble();
        while (nota < 0 || nota > 10) {
            System.out.println("nota invalida! tente novamente: ");
            nota = teclado.nextDouble();
        }
        System.out.println("senha valida! ");
    }
}
