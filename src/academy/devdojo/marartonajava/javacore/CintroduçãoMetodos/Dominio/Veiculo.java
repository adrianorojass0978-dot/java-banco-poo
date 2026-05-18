package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Veiculo {
    protected String Marca;
    protected double Velocidade;
    public Veiculo (String marca, double velocidade) {
        this.Marca = marca;
        this.Velocidade = velocidade;
    }

    public void aclererar () {
        System.out.println(this.Marca + "acelerou demais! ");
    }
}
