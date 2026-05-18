import java.util.Scanner;
public class exerciciojava24 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("VALIDAÇÃO DE SENHA ");
        int letrauper = 0;
        int numero = 0;
        boolean valida = false;
        while (!valida) {
            System.out.println("digite a senha:" );
            String senha = teclado.nextLine();
            letrauper = 0;
            numero = 0;
            for (int i = 0; i < senha.length(); i++) {
                char c = senha.charAt(i);
                if (Character.isUpperCase(c)) {
                    letrauper++;
                }
                if (Character.isDigit(c)) {
                    numero++;
                }
            }
            if (senha.length()>= 8 && letrauper > 0 && numero > 0) {
                valida = true;
                System.out.println("senha valida com sucesso!");
            }
            else {
                System.out.println("não foi possivel criar a senha! precisa ter pelo menos uma letra maiuscula, 1 numero e o 8 caractere");
            }

        }

    }
}
