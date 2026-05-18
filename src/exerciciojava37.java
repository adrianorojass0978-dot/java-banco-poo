public class exerciciojava37 {
        public static void main(String[] args) {
            int[] num = {5,4,7,9,8,6,2};
            int quant = 0;
            for (int i = 0; i < num.length; i++) {
                if (num[i] % 2 == 0 ) {
                    System.out.println("numero par: " + num[i]);
                    quant += num[i];


                }
            }
            System.out.println("a quantidade de numeros pares é: " + quant);
        }
}
