public class exercicojava40 {
    public static void main(String[] args) {
        int[] num = {6,8,5,1,7,4};
        int maior = num[0];
        int segundomaior = num[0];
        for (int i = 0; i < num.length; i++) {
            if (num[i] > maior) {
                segundomaior = maior;
                maior = num[i];
            } else if (num [i] > segundomaior && num[i] != maior) {
                segundomaior = num[i];

            }
        }
        System.out.println("o numero maior dessa lista é: " + maior + "\ne o segundo maior é: " + segundomaior);


    }
}
