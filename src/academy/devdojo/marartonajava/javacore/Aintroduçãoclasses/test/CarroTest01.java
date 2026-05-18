package academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.test;

import academy.devdojo.marartonajava.javacore.Aintroduçãoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();
        carro1.nome = "adriano";
        carro2.nome = "joão";
        carro1.modelo = "mercedes";
        carro2.modelo = " Lamborghini";
        carro1.ano = 2011;
        carro2.ano = 2020;
        System.out.println("o dono do primerio carro é: " + carro1.nome + "\no modelo do carro dele é:" + carro1.modelo + "\no ano do carro é:" + carro1.ano);
        System.out.println("=======================================================");
        System.out.println("o dono do segundo carro é: " + carro2.nome + "\no modelo do carro dele é:" + carro2.modelo + "\no ano do carro é:" + carro2.ano);
    }
}
