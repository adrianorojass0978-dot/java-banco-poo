import java.util.Scanner;
public class exerciciojava50 {
    static Scanner teclado = new Scanner(System.in);
    static String[] alunos = new String[10];
    static int aluno = 0;

    static void cadastrarAluno() {
        System.out.println("cadastrar aluno: ");
        teclado.nextLine();
        alunos[aluno++] = teclado.nextLine();
    }
    static void buscaraluno() {
        System.out.println("buscar aluno cadastrado: ");
        if (aluno == 0) {
            System.out.println("aluno não cadastrado!");
        } else {
            for (int i = 0; i < aluno; i++) {
                System.out.println(alunos[i]);
            }
        }
    }
    static void sairsistema() {
        System.out.println("saindo...");

    }
    public static void main(String[] args) {
        int opção;
        do {
            System.out.println("qual opção voçê deseja: ");
            System.out.println("OPÇÃO 1 - CADASTRAR ALUNO: ");
            System.out.println("OPÇÃO 2 - BUSCAR ALUNO CADASTRADO: ");
            System.out.println("OPÇÃO 3 - SAIR: ");
            opção = teclado.nextInt();
            switch (opção) {
                case 1:
                    cadastrarAluno(); // ← só isso!
                    break;
                case 2:
                    buscaraluno();// ainda igual ao seu
                    break;
                case 3:
                    sairsistema();
                    break;
            }
        } while (opção != 3);
    }
}
