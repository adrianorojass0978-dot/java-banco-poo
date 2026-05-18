package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class ContaBancaria {
    public String titular;
    public double saldo;
    public int numeroConta;

    public void depositar (double valor) {
        saldo = saldo + valor;

    }
    public void sacar (double valor) {
        saldo = saldo - valor;
    }
    public void verSaldo () {
        System.out.println("seu saldo atual é: " + saldo);
    }

}
