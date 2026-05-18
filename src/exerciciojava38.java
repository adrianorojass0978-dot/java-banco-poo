public class exerciciojava38 {
    public static void main(String[] args) {

        int[] num = {4, 6, 8, 10};
        int soma = 0;
        double media = 0;

        for (int i = 0; i < num.length; i++) {
            soma += num[i];
        }

        media = (double) soma / num.length;

        System.out.println("A média é: " + media);
    }
}
