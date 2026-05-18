public class exerciciojava42 {
    public static void main(String[] args) {
        int [] num = {4,5,6,2,0,7,9};
        int valorencontrado = 10;
        boolean encontrado = false;
        for (int i = 0; i < num.length; i++) {
            if (num[i] == valorencontrado) {
                encontrado = true;
            }
            }
        if (encontrado) {
            System.out.println("Número encontrado!");
        } else {
            System.out.println("Número NÃO encontrado!");
        }
        }



    }
