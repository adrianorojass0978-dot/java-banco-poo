package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Gerente extends Funcionario {
    public Gerente (String nome, double salario) {
        super(nome, salario);
    }
    public void gerenciarequipe () {
        System.out.println(this.Nome + " vai gerencia a equipe daqui pra frente! ");
    }
}
