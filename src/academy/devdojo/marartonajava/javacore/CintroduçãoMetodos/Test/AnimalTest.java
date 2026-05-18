package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Animal02;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Cachoorro02;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Gato02;

public class AnimalTest {
    public static void main(String[] args) {
        Animal02 animal02 = new Animal02();
        Cachoorro02 cachoorro02 = new Cachoorro02();
        Gato02 gato02 = new Gato02();
        cachoorro02.fazersom();
        gato02.fazersom();
    }
}
