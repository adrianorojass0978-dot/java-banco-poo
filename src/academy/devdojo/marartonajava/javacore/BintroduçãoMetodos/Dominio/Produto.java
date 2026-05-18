package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Produto {
    public String nome;
    public double preço;
    public int quantidade;

    public void exibirinfo () {

        System.out.println("\nnome: " +  nome + "\npreço: " + preço + "\nquantidade de produto: " + quantidade);
    }

}
