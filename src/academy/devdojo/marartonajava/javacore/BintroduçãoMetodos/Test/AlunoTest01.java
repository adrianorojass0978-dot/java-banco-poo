package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Aluno;

public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.setNome("adriano du corre");
        aluno.setNota(9.5);
        System.out.println("o estudande: " + aluno.getNome() + "\ntirou essa nota na media final: " + aluno.getNota());
    }
}
