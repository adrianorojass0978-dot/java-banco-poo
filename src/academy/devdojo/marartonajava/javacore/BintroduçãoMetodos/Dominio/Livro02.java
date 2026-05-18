package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Livro02 {
    private String Titulo;
    private String Autor;
    private double Preço;
    public Livro02 (String titulo, String autor, double preço) {
        this.Titulo = titulo;
        this.Autor = autor;
        if (preço < 0) {
            System.out.println("Preço invalido! ");
            return;
        }
        this.Preço = preço;
    }
    public void exibirinfo () {
        System.out.println(this.Titulo);
        System.out.println(this.Autor);
        System.out.println(this.Preço);
    }
    public String getTitulo () {
        return this.Titulo;
    }
    public String getAutor () {
        return this.Autor;
    }
    public double getPreço () {
        return this.Preço;
    }
}
