public class exerciciojava57 {
    static int maior(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static void main(String[] args) {
        System.out.println("o maior entre os dois numeros é: " + maior(10, 9));
    }
}
