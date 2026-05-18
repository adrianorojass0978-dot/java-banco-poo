package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Animal;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Cachorro;

public class CachorroTest {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("puto cafajeste, " , 20);
        cachorro.latir();
        cachorro.comer();
    }

}
