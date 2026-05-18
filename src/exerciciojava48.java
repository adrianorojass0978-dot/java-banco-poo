import java.util.Scanner;
public class exerciciojava48 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] alunos = new String[10];
        int opção;
        do {
            System.out.println("qual opção deseja? ");
            System.out.println("opção 1: cadastrar aluno: ");
            System.out.println("opção 2: buscar aluno: ");
            System.out.println("opção 3: sair! ");
            opção = teclado.nextInt();
            switch (opção) {
                case 1:
                    System.out.println("cadastrar aluno: ");
                    break;
                case 2:
                    System.out.println("buscar aluno: ");
                    break;
                case 3:
                    System.out.println("sair");
                    break;
                default:
                    System.out.println("opção não disponivel! ");
                    break;
            }
        } while (opção !=3);
    }
}