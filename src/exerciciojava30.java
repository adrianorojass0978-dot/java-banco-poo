import java.util.Arrays;

public class exerciciojava30 {
    public static void main(String[] args) {

        int x[] = {5, 1, 8, 96, 44, 32};

        Arrays.sort(x); // ORDENA primeiro

        for (int valor : x) {
            System.out.print(valor + " ");
        }

        System.out.println();

        int p = Arrays.binarySearch(x, 8);
        System.out.println("o valor foi encontrado na posição: " + p);
    }
}