public class exerciciojava35 {
    public static void main(String[] args) {
        int[] num = {5,4,5,4,5};
        int soma = 0;
        for (int i = 0; i < num.length; i++) {
            soma += num[i];
        }
        System.out.println("a somal total dos numeros é: " + soma);
    }
}
