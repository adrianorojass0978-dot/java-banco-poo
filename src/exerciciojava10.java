import java.util.Scanner;

public class exerciciojava10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num1 = teclado.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = teclado.nextInt();

        System.out.print("Qual operação deseja fazer? (+, -, *, /): ");
        char ope = teclado.next().charAt(0);

        double resultado = 0;

        if (ope == '+') {
            resultado = num1 + num2;
        } else if (ope == '-') {
            resultado = num1 - num2;
        } else if (ope == '*') {
            resultado = num1 * num2;
        } else if (ope == '/') {
            if (num2 != 0) {
                resultado = (double) num1 / num2;
            } else {
                System.out.println("Erro: divisão por zero!");
                return;
            }
        } else {
            System.out.println("Operação inválida!");
            return;
        }

        System.out.println("Resultado " + resultado);
    }
}
