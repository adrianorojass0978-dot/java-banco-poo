package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;
public class ImpressoraEstudande {
    public void imprime (Estudande estudande) {
        ImpressoraEstudande impressora = new ImpressoraEstudande();
        System.out.println("=======================================");
        estudande.nome = "gohan";

        System.out.println(estudande.nome);
        System.out.println(estudande.idade);
        System.out.println(estudande.sexo);
    }
}
