package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Aluno02;

public class AlunoTest02 {
    public static void main(String[] args) {
        Aluno02 aluno02 = new Aluno02("adriano" , 17908866, 8.5);
        aluno02.exibirinfo();
        System.out.println(aluno02.aprovado());

    }
}
