package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Aluno02 {
    private String Nome;
    private int Matricula;
    private double Nota;

    public Aluno02 (String nome, int matricula, double nota) {
        this.Nome = nome;
        this.Matricula = matricula;
        if (nota < 0 ) {
            System.out.println("Nota invalida! ");
            return;
        } else if (nota > 10) {
            System.out.println("Essa nota não é permitida! ");
            return;
        }
        this.Nota = nota;
    }
    public void exibirinfo () {
        System.out.println(this.Nome);
        System.out.println(this.Matricula);
        System.out.println(this.Nota);
    }
    public boolean aprovado () {
        return this.Nota >= 7;
    }

    public String getNome () {
        return this.Nome;
    }
    public int getMatricula () {
        return this.Matricula;
    }
}
