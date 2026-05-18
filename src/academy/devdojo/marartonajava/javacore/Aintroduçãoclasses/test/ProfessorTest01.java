package academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.test;

import academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.dominio.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.nome = "jose";
        professor.idade = 36;
        professor.sexo = 'm';
        System.out.println("nome do professor:" + professor.nome + "\nidade do professor:" + professor.idade + "\nsexo do professor:" + professor.sexo);
    }
}
