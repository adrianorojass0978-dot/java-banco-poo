public class exercicojava41 {
    public static void main(String[] args) {
        int[] num = {8,3,6,4,0,9,7};
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num.length; j++) {
                if (num[i] > num [j]) {
                    int temp = num[i];
                    num[i] = num[j];
                    num [j] = temp;
                }

            }
        }
        System.out.println("ordem dos numeros: ");
        for (int i = 0; i< num.length; i++) {
            System.out.println(num[i] + " ");
        }
    }
}

