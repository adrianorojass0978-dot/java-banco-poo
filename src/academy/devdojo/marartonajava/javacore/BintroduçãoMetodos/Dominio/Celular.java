package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Celular {
    public String marca;
    public String modelo;
    public double preço;

    public void exibirinfo () {
        System.out.println(this.marca);
        System.out.println(this.modelo);
        System.out.println(this.preço);
    }
}
