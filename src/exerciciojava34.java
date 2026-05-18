public class exerciciojava34 {
    public static void main(String[] args) {
         int num[] = {6,5,4,3,2,1};
         int maior = num[0];
         int menor = num[0];
         int posmai = 0;
         int posmen = 0;
         for (int i = 1; i < num.length; i++ ) {
             if (num[i] > maior) {
                 maior = num[i];
                 posmai = i;
             }
             if (num [i] < menor) {
                 menor = num[i];
                 posmen = i;
             }
         }
        System.out.println("o numero maior é: " + maior + ", e ele foi encontrado na posiçao: " + posmai);
        System.out.println("o numero menor é: " + menor + ", e ele ta na posição: " + posmen);
    }
}
