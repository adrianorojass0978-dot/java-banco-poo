package academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.test;

import academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.dominio.Estudande;

public class EstudandeTest02 {
    public static void main(String[] args) {
        Estudande estudande = new Estudande();
        Estudande estudande2 = new Estudande();
       estudande.nome = "ban";
       estudande2.nome = "luffy";
        System.out.println(estudande.nome);
        System.out.println(estudande.idade);
        System.out.println(estudande.sexo);

        System.out.println("----------------------------");

        System.out.println(estudande2.nome);
        System.out.println(estudande2.idade);
        System.out.println(estudande2.sexo);




    }
}
