import java.util.Scanner;
public class exercicojava53 {
    static Scanner teclado = new Scanner(System.in);
    static String[] alunos = new String[10];
    static int aluno = 0;

    static void cadastrarAluno() {
        System.out.println("cadastrar aluno: ");
        teclado.nextLine();
        alunos[aluno++] = teclado.nextLine();
    }
    static void buscaraluno(String nomebusca) {
        System.out.println("buscar aluno cadastrado: ");
        if (aluno == 0) {
            System.out.println("aluno não cadastrado!");
        } else {
            for (int i = 0; i < aluno; i++) {
                if (alunos[i].equalsIgnoreCase(nomebusca))
                    System.out.println(alunos[i]);
            }
        }
    }
    static void sairsistema() {
        System.out.println("saindo...");

    }
    static void removeraluno () {
        System.out.println("qual aluno deseja remover da lista: ");
        teclado.nextLine();
        String nome = teclado.nextLine();
        System.out.println("o aluno(a) " + nome + ", foi removido(a) da lista");
        for (int i = 0; i < aluno; i++) {
            if (alunos[i].equalsIgnoreCase(nome)) {
                for (int j = i; j < aluno - 1; j++) {
                    alunos[j] = alunos [j + 1];
                }
                aluno--;
            }
        }
    }
    static int contaralunos() {
        return aluno;
    }

    public static void main(String[] args) {
        int opção;
        do {
            System.out.println("qual opção voçê deseja: ");
            System.out.println("OPÇÃO 1 - CADASTRAR ALUNO: ");
            System.out.println("OPÇÃO 2 - BUSCAR ALUNO CADASTRADO: ");
            System.out.println("OPÇÃO 3 - SAIR: ");
            System.out.println("OPÇÃO 4 - REMOVER ALUNO DO LISTA: ");
            System.out.println("OPÇÃO 5 - QUANTIDADE DE ALUNOS CADASTRADO NA LISTA: ");
            opção = teclado.nextInt();
            switch (opção) {
                case 1:
                    cadastrarAluno(); // ← só isso!
                    break;
                case 2:
                    teclado.nextLine();
                    String nomebusca = teclado.nextLine();
                    buscaraluno(nomebusca);
                    break;
                case 3:
                    sairsistema();
                    break;
                case 4:
                    removeraluno();
                    break;
                case 5:
                    int total = contaralunos();
                    System.out.println("a um total de " + aluno + ", 1" + "na lista");
                    break;
            }
        } while (opção != 3);
    }
}
