package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Circulo;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Forma;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Quadrado;

public class FormaTest {
    public static void main(String[] args) {
        Forma forma = new Forma();
        Circulo circulo = new Circulo(14.5);
        Quadrado quadrado = new Quadrado(5.5);
        circulo.Calculararea();
        quadrado.Calculararea();
    }
}
