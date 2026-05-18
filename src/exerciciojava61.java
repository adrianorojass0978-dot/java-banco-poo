import java.util.Scanner;
import java.util.ArrayList;
public class exerciciojava61 {
    static Scanner teclado = new Scanner(System.in);
    static ArrayList<String> alunos = new ArrayList<>();

    static void cadastraraluno() {
        System.out.println("cadastrar aluno: ");
        teclado.nextLine();
        String nome = teclado.nextLine();
        alunos.add(nome);

    }

    static void buscaraluno() {
        System.out.println("buscar aluno cadastrado: ");
        if (alunos.isEmpty()) {
            System.out.println("aluno não encontrado");
        } else {
            for (int i = 0; i < alunos.size(); i++) {
                System.out.println(alunos.get(i));
            }
        }

    }

    static void removeraluno() {
        System.out.println("qual aluno deseja remover da lista: ");
        teclado.nextLine();
        String pessoa = teclado.nextLine();
        alunos.remove(pessoa);
        System.out.println("o aluno(a) " + pessoa + ", foi removido(A) da lista");
    }

    static int contaralunos() {
        return alunos.size();
    }

    static void sair() {
        System.out.println("saindo...");
    }

    public static void main(String[] args) {
        int opção;
        do {
            System.out.println("qual opção você deseja: ");
            System.out.println("OPÇÃO 1 - CADASTRADO DE ALUNO: ");
            System.out.println("OPÇÃO 2 - BUSCAR ALUNOS CADASTRADO: ");
            System.out.println("OPÇÃO 3 - REMOVER ALUNO: ");
            System.out.println("OPÇÃO 4 - VER QUANTIDADE DE ALUNOS CADASTRADO: ");
            System.out.println("OPÇÃO 5 - SAIR DO MENU: ");
            opção = teclado.nextInt();
            switch (opção) {
                case 1:
                    cadastraraluno();
                    break;
                case 2:
                    buscaraluno();
                    break;
                case 3:
                    removeraluno();
                    break;
                case 4:
                    System.out.println(" a um total de alunos na lista de: " + contaralunos());
                    break;
                case 5:
                    sair();
                    break;
            }



        } while (opção != 5);
    }
}
