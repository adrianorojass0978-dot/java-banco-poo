package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Pessoa02 {
    private String Nome;
    private int Idade;

    public Pessoa02(String nome, int idade) {
        this.Nome = nome;
        this.Idade = idade;

    }
    public void Imprime () {
        System.out.println(this.Nome);
        System.out.println(this.Idade);
    }
    public String getNome () {
        return this.Nome;
    }
    public int getIdade () {
        return this.Idade;
    }
}
