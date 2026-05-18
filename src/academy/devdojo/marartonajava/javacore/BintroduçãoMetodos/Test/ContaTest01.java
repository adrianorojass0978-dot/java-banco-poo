package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;
import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.ContaBancaria;

public class ContaTest01 {
    public static void main(String[] args) {
        ContaBancaria contaBancaria = new ContaBancaria();

        contaBancaria.titular = "adriano";
        contaBancaria.numeroConta = 12346;
        contaBancaria.saldo = 1.500;
        System.out.println("==============================================");
        contaBancaria.depositar(100.50);
        contaBancaria.sacar(100);
        contaBancaria.verSaldo();
        System.out.println("nome do titular da conta: " + contaBancaria.titular + "\nnumero da conta: " + contaBancaria.numeroConta + "\nsaldo da conta: " + contaBancaria.saldo);
    }
}
