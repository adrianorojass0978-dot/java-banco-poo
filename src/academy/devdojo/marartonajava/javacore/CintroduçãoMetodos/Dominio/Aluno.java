package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Aluno extends Pessoa {
    private int Matricula;
    public Aluno (String nome, int idade, int matricula) {
        super(nome, idade);
        this.Matricula = matricula;
    }
    public void estudar () {
        System.out.println(this.Nome + "esta preste a estudar java, " + "ele tem apenas " + this.Idade + " anos" + "a matricula de aluno dele é: " + this.Matricula);
    }
}
