import java.util.Scanner;
public class exerciciojava63 {
    static Scanner teclado = new Scanner(System.in);
    static String contabanco = "";
    static String senhabanco = "";
    static float saldobanco = 0;

    static void cadastrodeconta () {
        System.out.println("CADASTRO DE CONTA: : ");
        System.out.println("CRIAR USUARIO");
        teclado.nextLine();
        contabanco = teclado.nextLine();
        System.out.println("CRIAR SENHA: ");
        senhabanco = teclado.nextLine();
        System.out.println("INFORME O SALDO DA CONTA: ");
        saldobanco = teclado.nextFloat();

    }
    static void depositar () {
        System.out.println("DEPOSITAR DINHEIRO: ");
        System.out.println("EM QUAL CONTA DESEJA DEPOSITAR: : ");
        teclado.nextLine();
        String contadigitada = teclado.nextLine();
        float saldep;
        if (contabanco.equals(contadigitada)) {
            System.out.println("CONTA LOCALIZADA! ");
            System.out.println("QUAL E O VALOR DO DEPOSITO: ");
            saldep = teclado.nextFloat();
            saldobanco = saldep + saldobanco;
            System.out.println("DEPOSITO REALIZADO COM SUCESSO! NOVO SALDO: " + saldobanco);


        } else {
            System.out.println("NÃO FOI POSSIVEL LOCALIZAR A CONTA, TENTE NOVAMENTE ! ");
        }


    }
    static void sacar() {
        System.out.println("INFORME A CONTA: ");
        teclado.nextLine();
        String contadigitada = teclado.nextLine();
        if (contabanco.equals(contadigitada)) {
            System.out.println("CONTA LOCALIZADA!");
            System.out.println("SEU SALDO ATUAL É: " + saldobanco);
            System.out.println("DIGITE O VALOR DO SAQUE: ");
            float valorsaque = teclado.nextFloat();
            teclado.nextLine();
            System.out.println("DESEJA CONTINUAR? SIM OU NÃO");
            String resposta = teclado.nextLine();
            if (resposta.equalsIgnoreCase("sim")) {
                if (saldobanco >= valorsaque) {
                    saldobanco = saldobanco - valorsaque;
                    System.out.println("SAQUE REALIZADO! NOVO SALDO: " + saldobanco);
                } else {
                    System.out.println("SALDO INSUFICIENTE!");
                }
            } else {
                System.out.println("ATÉ A PROXIMA!");
            }
        } else {
            System.out.println("CONTA NÃO ENCONTRADA!");
        }
    }
    static float versaldo () {
        return saldobanco;
    }
    static void sairdocadastrado () {
        System.out.println("ATE A PROXIMA. ");
    }

    public static void main(String[] args) {
        int menu;
        do {
            System.out.println("MENU 1 - CADASTRO DE USUARIO: ");
            System.out.println("MENU 2 - DEPOSITO: ");
            System.out.println("MENU 3 - SACAR DINHIERO: ");
            System.out.println("MENU 4 - VER SALDO ATUAL DA CONTA: ");
            System.out.println("MENU 5 - SAIR: ");
            System.out.println("QUAL OPÇÃO DESEJA ESCOLHER: ");
            menu = teclado.nextInt();
            switch (menu) {
                case 1:
                    cadastrodeconta();
                    break;
                case 2:
                    depositar();
                    break;
                case 3:
                    sacar();
                    break;
                case 4:
                    System.out.println("SEU SALDO ATUAL É: " + versaldo());
                    break;
                case 5:
                    sairdocadastrado();
                    break;
            }
        } while (menu != 5);
    }

}