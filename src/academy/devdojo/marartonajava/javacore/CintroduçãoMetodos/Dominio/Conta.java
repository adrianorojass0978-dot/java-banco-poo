package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Conta {
    private int id;
    private String senha;
    private String titular;
    private double saldo;
    public Conta (int id, String senha, String titular, double saldo) {
        this.id = id;
        this.senha = senha;
        this.titular = titular;
        this.saldo = saldo;
    }
    public void alterarSenha (String senhaatual,String novaSenha) {
        if (senhaatual.equals(senha)) {
            System.out.println("Senha correta! ");
            if (novaSenha.length() > 6) {
                System.out.println("Senha alterada com sucesso! ");
                this.senha = novaSenha;
            } else {
                System.out.println("Não foi possivel alterar a senha, Requisitos invalidos! ");
            }
        } else {
            System.out.println("Senha incorreta! ");
        }
    }
    public void depositar (double depositar) {
        if (depositar > 0) {
        } else {
            System.out.println("Não foi possivel realizar o deposito! Valor invalido");
            return;
        }
        this.saldo = this.saldo + depositar;
        System.out.println(this.saldo);

    }
    public void sacar (double sacar, String senhadigitada) {
        if (this.senha.equals(senhadigitada)) {
        } else {
            System.out.println("Senha incorreta, tente novamente mais tarde.");
            return;
        }
        if (sacar > 0) {;
        } else {
            System.out.println("Saque indisponivel! ");
            return;
        }
        if (this.saldo >= sacar) {
            System.out.println("Saque realizado com sucesso! ");
        } else {
            System.out.println("Saldo insuficiente! ");
            return;
        }
        this.saldo = this.saldo - sacar;
    }

    public void transferir (double transferir,String senhadigitada, Conta outraconta) {
        if (transferir > 0) {
        } else {
            System.out.println("Valor inválido! ");
            return;
        }
        if (this.senha.equals(senhadigitada)) {
        } else {
            System.out.println("Senha invalida! ");
            return;
        }
        if (this.saldo >= transferir) {
            System.out.println("Transferencia realizada com sucesso! ");
        } else {
            System.out.println("Não foi possivel realizar a transferencia!");
            return;
        }
        this.saldo = this.saldo - transferir;
        outraconta.depositar(transferir);
    }
    public void mostrarsaldo () {
        System.out.println("Seu saldo atualmente é: " + this.saldo);

    }
    public int getId () {
        return this.id;
    }

    public String getTitular() {
        return this.titular;
    }
    public String toString () {
       return "ID: " + id + "\nTITULAR: " + titular + "\nSALDO: " + saldo + "   ";
    }
    public String getSenha () {
        return this.senha;
    }
}

