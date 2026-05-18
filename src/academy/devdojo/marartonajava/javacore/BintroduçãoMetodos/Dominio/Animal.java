package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Animal {
    public String nome;
    public String especie;
    public int idade;

    public void exibirinfo () {
        System.out.println(this.nome);
        System.out.println(this.especie);
        System.out.println(this.idade);
    }
}
