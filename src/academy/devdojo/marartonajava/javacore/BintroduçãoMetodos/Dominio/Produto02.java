
    package academy.devdojo.marartonajava.javacore.BintroduçãoMetodos.Dominio;
    public class Produto02 {
        private String Nome;
        private double Preço;
        private int Quantidade;

        public void setNome(String nome) {
            this.Nome = nome;
        }
        public void setPreço(double preço) {
            if (preço < 0) {
                System.out.println("preço invalido!");
                return;
            }
            this.Preço = preço;
        }
        public void setQuantidade(int quant) {
            if (quant < 0) {
                System.out.println("quantidade invalida!");
                return;
            }
            this.Quantidade = quant;
        }
        public String getNome() {
            return this.Nome;
        }
        public double getPreço() {
            return this.Preço;
        }
        public int getQuantidade() {
            return this.Quantidade;
        }
    }
