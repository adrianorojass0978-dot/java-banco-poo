package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Aluno {
    private String Nome;
    private double Nota;

    public void setNome (String nome) {
        this.Nome = nome;
    }
    public void setNota (double nota) {
        if (nota > 10) {
            System.out.println("não é disponivel essa nota! ");
        } else if (nota < 0) {
            System.out.println("não é possivel nota abaixo de zero! ");
            return;
        }
        this.Nota = nota;
    }
    public String getNome (){
       return this.Nome;
    }
    public double getNota () {
        return this.Nota;
    }

}
