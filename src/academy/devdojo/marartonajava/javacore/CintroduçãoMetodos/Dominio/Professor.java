package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Professor extends Pessoa {
    private double Salario;
    public Professor (String nome, int idade, double salario) {
        super(nome, idade);
        this.Salario = salario;
    }
    public void ensinar () {
        System.out.println("O professor: " + this.Nome + "ele ensina programação orientada a objeto pelo youtube! ");
    }
}
