import java.util.Scanner;

public class exercicojava15 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String senha;
        boolean temLetra;
        boolean temNumero;

        while (true) {

            System.out.println("Digite uma senha:");
            senha = teclado.nextLine();

            temLetra = false;
            temNumero = false;

            for (int i = 0; i < senha.length(); i++) {

                char c = senha.charAt(i);

                if (Character.isLetter(c)) {
                    temLetra = true;
                }

                if (Character.isDigit(c)) {
                    temNumero = true;
                }
            }

            if (temLetra && temNumero) {
                break;
            } else {
                System.out.println("Senha inválida! precisa ter letra e número.");
            }
        }

        System.out.println("Senha válida!");
    }
}
