package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Retangulo {
    public double altura;
    public double largura;


    public double calculararea () {
        return altura * largura;
    }
    public double calcularPerimetro () {
        return (altura + largura) * 2;
    }
}
