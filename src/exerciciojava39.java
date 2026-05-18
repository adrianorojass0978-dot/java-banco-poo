public class exerciciojava39 {
    public static void main(String[] args) {
        int[] num = {2,9,6,8,7,1,0,5};
        int soma = 0;
        int quant = 0;
        double media = 0;
        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                System.out.println("os numeros pares sao: " + num[i]);
                soma += num[i];
                quant++;
            }


        }
        media = soma / quant;
        System.out.println("a quantidades de numeros pares é: " + quant);
        System.out.println("a soma dos numeros é: " + soma);
        System.out.println("Entanto, a media desses numero pares é: " + media);

    }
}
