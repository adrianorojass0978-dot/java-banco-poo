package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Livro {
    private String Titulo;
    private String Autor;
    private int Ano;
    private double Preço;
    public Livro(String titulo, String autor, int ano, double preço) {
        this.Titulo = titulo;
        this.Autor = autor;
        if (ano < 1000) {
            System.out.println("Tente buscar por outro ano, acima 1000! ");
            return;
        }
        this.Ano = ano;
        if (preço < 0) {
            System.out.println("Preço invalido! ");
            return;
        }
        this.Preço = preço;

    }
    public void exibirinfo () {
        System.out.println(this.Titulo);
        System.out.println(this.Autor);
        System.out.println(this.Ano);
        System.out.println(this.Preço);
    }
    public String getTitulo () {
        return this.Titulo;
    }
    public String getAutor () {
        return this.Autor;
    }
    public int getAno () {
        return this.Ano;
    }
    public double getPreço () {
        return this.Preço;
    }

}
