package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Desenvolvedor;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Funcionario;
import academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio.Gerente;

public class FuncionarioTest {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("joao", 2.600);
        Gerente gerente = new Gerente("marcos", 4.900);
        Desenvolvedor desenvolvedor = new Desenvolvedor("adriano" , 3.500);
        gerente.gerenciarequipe();
        desenvolvedor.programar();
        }
    }
