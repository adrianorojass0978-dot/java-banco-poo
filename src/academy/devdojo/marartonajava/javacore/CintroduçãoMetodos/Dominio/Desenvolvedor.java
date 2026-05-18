package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Desenvolvedor extends Funcionario {
    public Desenvolvedor (String nome, double salario) {
        super(nome, salario);
    }
    public void programar () {
        System.out.println(this.Nome + " esta programando java, saiu de python KKKK");
    }
}
