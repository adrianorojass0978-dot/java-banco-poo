package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Conta;

public class BancoTest01 {
    public static void main(String[] args) {
        Conta banco = new Conta();
        banco.setTitular("adri");
        banco.setSenha("cachorro mau123");
        banco.setSaldo(2.200);
        banco.depositar(1.000);
        banco.sacar(150.50 , "cachorro mau123");


        System.out.println("DADOS DO TITULAR: ");
        System.out.println("TITULAR DA CONTA: " + banco.getTitular());
        System.out.println("SALDO: " + banco.getSaldo());
        System.out.println("SENHA: " + banco.getSenha());
    }
}
