import java.util.Scanner;
public class exerciciojava14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite seu nome: ");
        String usuario = teclado.nextLine();
        System.out.println("digite sua senha: ");
        String senha = teclado.nextLine();
        while (senha.equals(usuario)) {
            System.out.println("senha não permitida! digite outra: ");
            senha = teclado.nextLine();


        }
        System.out.println("senha permitida! ");
    }
}
