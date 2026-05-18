package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Carro extends Veiculo {
    public Carro (String marca, double velocidade) {
        super(marca, velocidade);
    }
    public void ligararcondicionado () {
        System.out.println(this.Marca + "ligou o ar condicionado, ficou fresquinho! ");
    }

}
