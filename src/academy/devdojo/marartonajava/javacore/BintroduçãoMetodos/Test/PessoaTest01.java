package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Pesooa;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pesooa pesooa01 = new Pesooa();
        Pesooa pessoa02 = new Pesooa();

       pesooa01.nome = "adriano";
       pesooa01.idade = 17;
       pesooa01.altura = 1.78;
        System.out.println("======================================");
        pessoa02.nome = "hiago";
        pessoa02.idade = 19;
        pessoa02.altura = 1.75;
        System.out.println("\nnome: " + pesooa01.nome + "\nidade: " + pesooa01.idade + "\naltura: " + pesooa01.altura);

        System.out.println("==================================================");


        System.out.println("\nnome: " + pessoa02.nome + "\nidade: " + pessoa02.idade + "\naltura: " + pessoa02.altura);



    }


}
