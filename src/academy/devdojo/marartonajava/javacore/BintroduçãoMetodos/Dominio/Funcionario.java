package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double salario02;
    public double salario01;
    public double salario03;

    public double mediasalario() {
        return (salario01 + salario02 + salario03) / 3;
    }
}
