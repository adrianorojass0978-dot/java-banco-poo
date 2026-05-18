import java.util.Scanner;
public class exercicojava21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("DIGITE SEU USUARIO: ");
        String usuario = teclado.nextLine();
        int letras = 0;
        int numeros = 0;
        int simbolos = 0;
        boolean valida = false;
        while (!valida) {
            System.out.println("DIGITE A SENHA DO USUARIO: ");
            String senha = teclado.nextLine();
            letras = 0;
            numeros = 0;
            simbolos = 0;
            for (int i = 0; i < senha.length(); i++) {
                char c = senha.charAt(i);
                if (Character.isLetter(c)) {
                    letras++;
                }
                else if (Character.isDigit(c)) {
                    numeros++;
                }
                else {
                    simbolos++;
                }


            }
            if (senha.length() >= 6 && letras > 0 && numeros > 0 && simbolos > 0) {
                valida = true;
                System.out.println("senha valida! ");
            } else {
                System.out.println("senha não permitida! tente outra: ");
            }

        }
        System.out.println("LETRAS: " + letras );
        System.out.println("NUMEROS : " + numeros );
        System.out.println("SIMBOLOS: " + simbolos );



    }
}
