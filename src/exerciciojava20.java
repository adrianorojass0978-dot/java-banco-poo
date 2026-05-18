import java.util.Scanner;
public class exerciciojava20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite seu nome: ");
        String nome = teclado.nextLine();
        int letras = 0;
        for (int i = 0; i < nome.length(); i++) {
            char c = nome.charAt(i);
            if (Character.isLetter(c)) {
                letras++;

            }


        }
        System.out.println("LETRAS: " +  letras);




    }
}
