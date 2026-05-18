package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Livro {
    public String titulo;
    public String autor;
    public double preço;
    public int numerosdepaginas;

    public void exibirinfo () {
        System.out.println(this.titulo);
        System.out.println(this.autor);
        System.out.println(this.preço);
        System.out.println(this.numerosdepaginas);

    }
}
