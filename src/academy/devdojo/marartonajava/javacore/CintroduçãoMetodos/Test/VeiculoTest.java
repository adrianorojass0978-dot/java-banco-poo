package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Carro;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Moto;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Veiculo;

public class VeiculoTest {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo("ferrari, , " , 50.6);
        Carro carro = new Carro("mustang, , " , 98.5);
        Moto moto = new Moto("fan 160, , " , 69.9);
        veiculo.aclererar();
        carro.aclererar();
        moto.aclererar();
        carro.ligararcondicionado();
        moto.empinar();


    }

}