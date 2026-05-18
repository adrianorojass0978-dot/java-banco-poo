import java.util.Scanner;
public class exerciciojava17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("VALIDAÇAO DE SENHA   ");
        System.out.println("digite o nome do usuario: ");
        String usuario = teclado.nextLine();
        System.out.println("digite sua senha: ");
        String senha = teclado.next();
        int letras = 0;
        int numeros = 0;
        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (Character.isLetter(c)) {
                letras++;
            }
            if (Character.isDigit(c)) {
                numeros++;
            }


        }
        if (senha.length() >= 6 && letras > 0 && numeros > 0) {
            System.out.println("requisitos minimos ok! senha valida com sucesso! ");
        } else {
            System.out.println("senha não tem os requisitos minimos! , não foi dessa vez! ");
        }
    }
}
