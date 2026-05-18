package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Moto extends Veiculo {
   public Moto (String marca, double velocidade) {
       super (marca, velocidade);
   }
   public void empinar () {
       System.out.println(this.Marca + "enpinou ate la em cima a muito!, la na avenida paulista");
   }
}
