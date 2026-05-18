package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Celular;

public class CelularTest {
    public static void main(String[] args) {
        Celular celular = new Celular();
        celular.marca = "Sansug";
        celular.modelo = "a.25g";
        celular.preço = 900.99;


        celular.exibirinfo();
    }
}
