import java.util.Scanner;
public class exercicojava3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("digite o saldo: ");
        double saldo = teclado.nextDouble();
        double reajuste = saldo * 0.01;
        double novosaldo = saldo + reajuste;
        System.out.println("\no saldo atual é: " + saldo + "\ne recebeu um reajuste de %1 nele: " + reajuste + "\no novo saldo com saldo reajuste aplicado ficou: " + novosaldo);




    }
}
