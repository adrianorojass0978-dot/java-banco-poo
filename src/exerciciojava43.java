public class exerciciojava43 {
    public static void main(String[] args) {
        int[] num = {1,6,8,9,4,5,2,3,7,5,8};
        int valorencontrado = 8;
        int contador = 0;
        for (int i = 0; i < num.length;i++) {
            if (num[i] == valorencontrado) {
                System.out.println(i);
            }
        }
        }
    }
