package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;
import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.ContaBancaria02;

public class ContaBancariaTest02 {
    public static void main(String[] args) {
        ContaBancaria02 conta = new ContaBancaria02();
        conta.setTitular("Adriano");
        conta.setSaldo(1500.0);
        System.out.println(conta.getTitular());
        System.out.println(conta.getSaldo());
    }
}