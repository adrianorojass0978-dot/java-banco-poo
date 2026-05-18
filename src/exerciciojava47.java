public class exerciciojava47 {
    public static void main(String[] args) {
        int[] num = {4,6,8,9,5,7,67,8,9,8};
        int cont = 0;
        int valorpro = 8;
        for (int i = 0; i < num.length; i++) {
            if (num[i] == valorpro) {
                cont++;
                System.out.println("encontrado na posição: " + i);
            }
        }
        System.out.println("o numero " + valorpro + " apareceu " + cont + " vezes");


    }
}
