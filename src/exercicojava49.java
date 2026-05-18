import java.util.Scanner;
public class exercicojava49 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] alunos = new String[10];
        int opção;
        int aluno = 0;
        do {
            System.out.println("qual opção voçê deseja: ");
            System.out.println("OPÇÃO 1 - CADASTRAR ALUNO: ");
            System.out.println("OPÇÃO 2 - BUSCAR ALUNO CADASTRADO: ");
            System.out.println("OPÇÃO 3 - SAIR: ");
            opção = teclado.nextInt();
            switch (opção) {
                case 1:
                    System.out.println("cadastrar aluno: ");
                    teclado.nextLine();
                    alunos[aluno++] = teclado.nextLine();
                    break;
                case 2:
                    System.out.println("localizar alunos cadastrado: ");
                    if (aluno == 0) {
                        System.out.println("não tem aluno cadastrado com esse nome! ");
                    } else {
                        for (int i = 0; i < aluno; i++) {
                            System.out.println(alunos[i]);

                        }
                    }
                    break;
                case 3:
                    System.out.println("saindo...");
                    break;
                default:
                    System.out.println("opção indisponivel! ");
                    break;

            }
        } while (opção != 3);

    }
}
