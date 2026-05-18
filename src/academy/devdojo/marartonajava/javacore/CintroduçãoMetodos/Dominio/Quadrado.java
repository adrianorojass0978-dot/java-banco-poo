package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Quadrado extends Forma {
    private double Lado;
    public Quadrado (double lado) {
        this.Lado = lado;
    }
    @Override
    public void Calculararea () {
        System.out.println(" a area do quadrado é: " + Lado * Lado);
    }
}
