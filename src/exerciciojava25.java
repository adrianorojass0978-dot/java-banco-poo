import java.util.Scanner;
public class exerciciojava25 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String usuariocorreto = "admin";
        String senhacorreta = "1234";
        boolean logado = false;
        for (int i = 1; i <= 3; i++) {
            System.out.println("tentativa: " + i);
            System.out.println("digite seu usuario: ");
            String usuario = teclado.nextLine();
            System.out.println("digite a senha do usuario: ");
            String senha = teclado.nextLine();
            if (senha.equals(senhacorreta) && usuario.equals(usuariocorreto)) {
                System.out.println("analisando...");
                System.out.println("login correto!");
                logado = true;
                break;
            } else {
                System.out.println("não foi possivel fazer o login");
            }
            if (!logado ) {
                System.out.println("acesso bloqueado!");
            }


        }
    }
}
