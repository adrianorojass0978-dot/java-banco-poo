import java.util.Scanner;
public class exerciciojava18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("digite seu usuario: ");
        String usuario = teclado.nextLine();
        int letras = 0;
        int numeros = 0;
        for(int i = 0; i < usuario.length (); i++) {
            char c = usuario.charAt(i);
            if (Character.isLetter(c)) {
                letras ++;
            }
            if (Character.isDigit(c)) {
                numeros++;
            }


        }
        System.out.println("LETRAS: " + letras);
        System.out.println("NUMEROS: " + numeros);

    }
}
