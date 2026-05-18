public class exerciciojava44 {
    public static void main(String[] args) {
        int[] num = {2,4,6,8,10};
        int menor = num[0];
        int maior = num[0];
        int soma = 0;
        double media = 0;
        for (int i = 0; i < num.length; i++) {
            if (num[i] > maior) {
                maior = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }
            soma += num[i];
        }
        media = (double) soma / num.length;
        System.out.println("entrentado, o maior numero encontrado foi o : " + maior + "\ne o menor numero foi: " + menor +"\na soma de todos so numeros foi de: " + soma + "\na media dessa soma foi essa: " + media);
        }
    }
