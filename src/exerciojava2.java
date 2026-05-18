public class exerciojava2 {
    public static void main(String[] args) {
        int num1 = 8;
        int num2 = 9;
        int num3 = 7;
        int quant = 3;
        double media1 = (8 + 9 + 7) / 3.0;
        int num4 = 4;
        int num5= 5;
        int num6 = 6;
        int cont = 3;
        double media2 = (4 + 5 + 6)  / 3.0;
        double soma = media1 + media2;
        double mediadasmedias = soma / 2.0;
        System.out.println("PRIMEIRA SEQUENCIA NUMERICA: ");
        System.out.println("primeiro numero: " + num1);
        System.out.println("segundo numero: " + num2);
        System.out.println("terceiro numero: " + num3);
        System.out.println("quantidade de numero na primeira rodada: " + quant);
        System.out.println("medias dos tres primeiro numeros acima: " + media1);
        System.out.println("SEGUNDA SEQUENCIA NUMERICA: ");
        System.out.println("primeiro numero: " + num4);
        System.out.println("segundo numero: " + num5);
        System.out.println("teceiro numero: " + num6);
        System.out.println("quantidades de numeros nessa rodada: " + cont);
        System.out.println("media dos ultimos tres numeros: " + media2);
        System.out.println("a medias das medias é: " + mediadasmedias
        );

    }
}
