package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Animal;

public class animalTest {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.nome = "dinorex";
        animal.especie = "carnivoro";
        animal.idade = 101;

        animal.exibirinfo();
    }
}
