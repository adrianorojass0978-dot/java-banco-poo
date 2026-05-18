package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Triangulo {
    private double ladoA;
    private double ladoB;
    private double ladoC;
    public Triangulo (double ladoa, double ladob, double ladoc) {
        this.ladoA = ladoa;
        this.ladoB = ladob;
        this.ladoC = ladoc;

    }
    public double perimetro () {
        return this.ladoA + this.ladoB + this.ladoC;
    }
        public boolean isequilatero() {
            return ladoA == ladoB && ladoB == ladoC;
        }
    public double getLadoA () {
        return this.ladoA;
    }
    public double getLadoB () {
        return this.ladoB;
    }
    public double getLadoC () {
        return this.ladoC;
    }
}
