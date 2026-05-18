package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Funcionario;

public class FuncionarioTest {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "adriano";
        funcionario.idade = 18;
        funcionario.salario01 = 1.450f;
        funcionario.salario02 = 1.500f;
        funcionario.salario03 = 1.000f;
        System.out.println("1 - salario: " + String.format("%.3f", funcionario.salario01) + "\n2 - salario: " + String.format("%.3f", funcionario.salario02) + "\n3 - salario: " + String.format("%.3,;f", funcionario.salario03));
        System.out.println("entrentanto, somando os 3 salarios, a media salarial que o individou recebe é: ");
        System.out.println(String.format("%.3f" , funcionario.mediasalario()));

    }
}
