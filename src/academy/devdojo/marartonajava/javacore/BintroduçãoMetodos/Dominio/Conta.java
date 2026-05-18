package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Conta {
    private String Titular;
    private String Senha;
    private double Saldo;

    public void setTitular(String titular) {
        this.Titular = titular;
    }

    public void setSenha(String senha) {
        this.Senha = senha;

    }
    public void setSaldo(double saldo) {
        if(saldo < 0) {
            return;
        }
        this.Saldo = saldo;
    }

    public void depositar(double valor) {
        this.Saldo = this.Saldo + valor;
    }

    public void sacar(double valor, String senha) {
        if (!senha.equals(this.Senha)) {
            System.out.println("Senha incorreta! ");
            return;
        }
        if (valor > this.Saldo) {
            System.out.println("saldo insuficiente");
            return;
        }
        this.Saldo = this.Saldo - valor;

    }
    public String getTitular () {
        return this.Titular;
    }
    public String getSenha () {
        return this.Senha;
    }
    public double getSaldo () {
        return this.Saldo;
    }

}
