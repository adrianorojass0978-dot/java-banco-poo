package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

public class Circulo extends Forma {
   private double raio;
   public Circulo (double raio) {
       this.raio = raio;
   }
   @Override
    public void Calculararea () {
       System.out.println("a area do circulo é: " + 3.14 * raio * raio);

   }
    }

