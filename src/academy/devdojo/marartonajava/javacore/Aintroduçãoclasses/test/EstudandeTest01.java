package academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.test;

import academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.dominio.Estudande;

public class EstudandeTest01 {
    public static void main(String[] args) {
        Estudande estudande = new Estudande();
        estudande.nome =  "adrianinho";
        estudande.idade = 18;
        estudande.sexo = 'm';
        System.out.println(estudande.nome);
        System.out.println(estudande.idade);
        System.out.println(estudande.sexo);
        System.out.println(estudande);
    }
}
