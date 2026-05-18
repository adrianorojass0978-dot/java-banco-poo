import javax.swing.plaf.synth.SynthOptionPaneUI;

public class exerciciojava16 {
    public static void main(String[] args) {
        String nome = "adriano2211";
        int letra = 0;
        int numeros = 0;
        for (int i = 0; i < nome.length(); i++) {
            char c = nome.charAt(i);
            if (Character.isDigit(c)) {
                numeros++;
            }
            if (Character.isLetter(c)) {
                letra++;
            }

            }
        System.out.println("LETRAS: " + letra);
        System.out.println("NUMEROS: " + numeros);
        }
    }

