public class exerciciojava31 {
    public static void main(String[] args) {
        int[] num = {9, 8, 7, 6, 5};
        int maior = num[0];
        int menor = num[0];
        int segundomaior = Integer.MIN_VALUE;
        for (int i = 1; i < num.length; i++) {
            if (num[i] > maior) {
                segundomaior = maior;
                maior = num[i];
            } else if (num[i] > segundomaior) {
                segundomaior = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }

        }
        System.out.println("o maior numero é: " + maior);
        System.out.println("o segundo maior numero é: " + segundomaior);
        System.out.println("o menor numero é: " + menor);


    }
}