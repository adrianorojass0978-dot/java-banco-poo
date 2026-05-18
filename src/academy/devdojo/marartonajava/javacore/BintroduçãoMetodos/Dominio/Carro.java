package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Carro {
    private String Nome;
    private String Marca;
    private int Ano;
    public Carro (String nome, String marca ,int ano) {
        this.Nome = nome;
        this.Marca = marca;
        this.Ano = ano;
    }
    public void exibirinfo () {
        System.out.println(this.Nome);
        System.out.println(this.Marca);
        System.out.println(this.Ano);
    }
    public String getNome () {
        return this.Nome;
    }
    public String getMarca () {
        return this.Marca;
    }
    public int getAno () {
        return this.Ano;
    }
}
