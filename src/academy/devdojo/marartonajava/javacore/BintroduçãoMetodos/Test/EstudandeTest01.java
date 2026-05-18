package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Test;

import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.Estudande;
import academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio.ImpressoraEstudande;


public class EstudandeTest01 {
    public static void main(String[] args) {
        Estudande estudande01 = new Estudande();
        Estudande estudande02 = new Estudande();
        ImpressoraEstudande impressora = new ImpressoraEstudande(); // ← adiciona isso!

        estudande01.nome = "meliodas";
        estudande01.idade = 100;
        estudande01.sexo = 'M';

        estudande02.nome = "ban";
        estudande02.idade = 101;
        estudande02.sexo = 'M';

        impressora.imprime (estudande01);

        impressora.imprime (estudande02);
    }
}
