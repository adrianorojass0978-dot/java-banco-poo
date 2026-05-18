
import java.util.Scanner;
import java.util.ArrayList;
public class exerciciojava62 {
    static Scanner teclado = new Scanner(System.in);
    static ArrayList<String> mercadoriamercado = new ArrayList<>();

    static void cadastrarmercadoria() {
        System.out.println("que mercadoria deseja adicionar ao estoque: ");
        teclado.nextLine();
        String mercadoria = teclado.nextLine();
        mercadoriamercado.add(mercadoria);
        System.out.println("qual é o preço dessa mercadoria: ");
        float valormer = teclado.nextFloat();
        System.out.println("a mercadoria " + mercadoria + ", ela foi adicionada no estoque, o preço dela é de: " + valormer);

    }

    static void bsucarmercadoria() {
        System.out.println("ver quais mercadorias estão no estoque: ");
        if (mercadoriamercado.isEmpty()) {
            System.out.println("não foi possivel localiar a mercadoria no sistema de estoque ! tente novamente!");

        } else {
            for (int i = 0; i < mercadoriamercado.size(); i++) {
                System.out.println("- " + mercadoriamercado.get(i));
            }
        }
    }

    static void removermercadoria() {
        System.out.println("qual mercadoria deseja remover do estoque: ");
        teclado.nextLine();
        String remomer = teclado.nextLine();
        mercadoriamercado.remove(remomer);
        System.out.println("a mercadoria " + remomer + ", foi removido do estoque ");


    }
    static void sairdoestoque () {
        System.out.println("saindo do estoque... ");
    }

    public static void main(String[] args) {
        int estoque;
        do {
            System.out.println("MENU OPÇOES DE MERCADORIAS: ");
            System.out.println("MENU 1 - CADASTRAR MERCADORIA E PREÇOS NO ESTOQUE: ");
            System.out.println("MENU 2 - BUSCAR MERCADORIA DENTRO DO ESTOQUE: ");
            System.out.println("MENU 3 - REMOVER MERCADORIA DO ESTOQUE:  ");
            System.out.println("MENU 4 - SAIR DO MENU: ");
            estoque = teclado.nextInt();
            switch (estoque) {
                case 1:
                    cadastrarmercadoria();
                    break;
                case 2:
                    bsucarmercadoria();
                    break;
                case 3:
                    removermercadoria();
                    break;
                case 4:
                    sairdoestoque();
                    break;

            }
        } while (estoque != 4);

    }
}
