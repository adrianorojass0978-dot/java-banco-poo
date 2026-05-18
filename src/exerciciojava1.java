import java.util.Scanner;
public class exerciciojava1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite sua idade: ");
        int idade = teclado.nextInt();
        System.out.println("digite os ano: ");
        int ano =  teclado.nextInt();
        System.out.println("digite os meses: ");
        int meses = teclado.nextInt();
        System.out.println("digite os dia");
        int dia = teclado.nextInt();
        int con = (ano * 365) + (meses * 30) +dia;
        System.out.println("total de dias: " + con);






    }
}
