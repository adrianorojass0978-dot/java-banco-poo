package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Aluno;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Pessoa;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Professor;

public class PessoaTest {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("gustavo" , 23);
        Aluno aluno = new Aluno("adriano, , " ,17, 900350552 );
        Professor professor = new Professor("gustavo guanabara", 32, 4.500);
        aluno.estudar();
        professor.ensinar();
    }
}