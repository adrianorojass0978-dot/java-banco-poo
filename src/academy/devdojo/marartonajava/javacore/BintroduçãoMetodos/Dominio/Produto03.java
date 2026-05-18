package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Produto03 {
    private String Nome;
    private double Preço;
    private int Quantidade;
    public Produto03 (String nome, double preço, int quantidade) {
        this.Nome = nome;
        if (preço < 0) {
            System.out.println("Numero indisponivel! ");
            return;
        }
        this.Preço = preço;
        if (quantidade < 0) {
            System.out.println("Quantidade indisponivel! ");
            return;
        }
        this.Quantidade = quantidade;
    }
    public double valortotal () {
        return this.Preço * this.Quantidade;
    }
    public String getNome (){
        return this.Nome;
    }
    public double getPreço () {
        return this.Preço;
    }
    public int getQuantidade () {
        return this.Quantidade;
    }
}
