package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;

public class Funcionario02 {
    private String Nome;
    private String Cargo;
    private double Salario;

    public void setNome (String nome) {
        this.Nome = nome;
    }
    public void setCargo(String cargo) {
        this.Cargo = cargo;
    }
    public void setSalario (double salario) {
        if (salario < 0) {
            System.out.println("saldo invalido! ");
            return;
        }
        this.Salario = salario;
    }
    public void aumentaeSalario (double percentual) {
        if (percentual < 0) {
            System.out.println("não é possivel dar esse aumento! ");
            return;
        }
        this.Salario = this.Salario + (this.Salario * percentual / 100);
    }
    public void exibirinfio() {
        System.out.println(this.Nome);
        System.out.println(this.Cargo);
        System.out.println(this.Salario);
    }

}
