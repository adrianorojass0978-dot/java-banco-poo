package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class ContaBancaria02 {
    private String titular;
    private double saldo;

    public void setTitular (String nome) {
        this.titular = nome;
    }
    public void setSaldo (double saldo1) {
        if (saldo1 < 0) {
            System.out.println("saldo indisponivel! ");
            return;
        }
        this.saldo = saldo1;
    }
    public String getTitular () {
        return this.titular;

    }
    public double getSaldo () {
        return this.saldo;
    }
}
