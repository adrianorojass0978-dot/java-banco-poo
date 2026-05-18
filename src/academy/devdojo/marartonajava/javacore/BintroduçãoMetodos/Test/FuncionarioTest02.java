package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Funcionario02;

public class FuncionarioTest02 {
    public static void main(String[] args) {
        Funcionario02 funcionario02 = new Funcionario02();
        funcionario02.setNome("adriano");
        funcionario02.setCargo("DEV JUNIOR");
        funcionario02.setSalario(3.500);
        funcionario02.aumentaeSalario(3.000);
        funcionario02.exibirinfio();

    }
}
