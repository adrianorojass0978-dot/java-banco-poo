package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Animal {
    protected String Nome;
    protected int Idade;

    public Animal (String nome, int idade ) {
        this.Nome = nome;
        this.Idade = idade;
    }
    public void comer () {
        System.out.println(this.Nome + "esta comendo!");
    }
    }
