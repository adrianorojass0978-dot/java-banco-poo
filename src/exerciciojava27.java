public class exerciciojava27 {
    public static void main(String[] args) {
        String mes [] = {"jan", "fev", "mar", "abr", "mai", "jun", "jul", "set", "out", "nov", "dez"};
        int tot [] = {31, 28, 31, 30, 31, 30, 31, 31};
        for(int i = 0; i<mes.length; i++) {
            System.out.println("o mes de " + mes[i] + " tem " + tot[i] + " dias ao todo");
        }
    }
}
