package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        criarContasInicias(banco);
        Scanner teclado = new Scanner(System.in);
        boolean rodando = true;
        Conta contaLogada = null;
        int opçoes;
        int id = 0;
        while (rodando) {
            System.out.println("OPÇÃO  1 - LOGIN");
            System.out.println("OPÇÃO  2 - CRIAR CONTA");
            System.out.println("OPÇÃO  3 - DEPOSITAR");
            System.out.println("OPÇÃO  4 - SACAR");
            System.out.println("OPÇÃO  5 - TRANSFERIR");
            System.out.println("OPÇÃO  6 - MOSTRAR SALDO");
            System.out.println("OPÇÃO  7 - LISTAR CONTA");
            System.out.println("OPÇÃO  8 -  ALTERAR SENHA");
            System.out.println("OPÇÃO  9 - REMOVER CONTA");
            System.out.println("OPÇÃO 10 - LOGOUT");
            System.out.println("OPÇÃO 11 - SAIR");

            opçoes = teclado.nextInt();
            switch (opçoes) {
                case 1:
                    System.out.println("Digite o ID da conta: ");
                    id = teclado.nextInt();
                    Conta contalogin = banco.buscarConta(id);
                    if (banco.buscarConta(id) == null) {
                        System.out.println("ID não localizado! ");
                    } else {
                        System.out.println("Digite a senha da conta: ");
                        String senhalog = teclado.next();
                        if (senhalog.equals(contalogin.getSenha())) {
                            System.out.println("Login realizado com sucesso! ");
                            contaLogada = contalogin;
                        } else {
                            System.out.println("Não foi possivel realizar o login! ");
                        }
                    }
                    break;


                case 2:
                    System.out.println("Digite o id conta: ");
                    id = teclado.nextInt();
                    Conta contaExistente = banco.buscarConta(id);
                    if ( contaExistente != null) {
                        System.out.println("ID ja cadastrado! ");
                    } else {
                        teclado.nextLine();
                        System.out.println("Informe o titular da conta: ");
                        String dono = teclado.nextLine();
                        System.out.println("Digite a senha: ");
                        String sen = teclado.next();
                        if (sen.length() >= 6) {
                            Conta conta = new Conta(id, sen, dono, 0);
                            banco.adicionarConta(conta);
                            System.out.println("Conta criada com sucesso! ");
                        } else {
                            System.out.println("Não foi possivel criar a conta! Requisitos invalidos");
                        }
                    }
                    break;


                case 3:
                    if (contaLogada == null) {
                        System.out.println("Faça login primeiro! ");
                    } else {
                        System.out.println("Informe o valor do deposito: ");
                        double valdep = teclado.nextDouble();
                        contaLogada.depositar(valdep);
                    }
                    break;

                case 4:
                    if (contaLogada == null) {
                        System.out.println("Login necessario");
                    } else {
                        System.out.println("Qual o valor do saque: ");
                        double valsaq = teclado.nextDouble();
                        String senhasaq = teclado.next();
                        contaLogada.sacar(valsaq, senhasaq);
                    }
                    break;
                case 5:
                    if (contaLogada == null) {
                        System.out.println("Login necessario! ");
                    } else {
                        System.out.println("Informe o id de quem vai receber: ");
                        id = teclado.nextInt();
                        Conta contaDestino = null;
                        contaDestino = banco.buscarConta(id);
                        if (contaDestino == null) {
                            System.out.println("Conta não encontrada! ");
                        } else if (contaDestino.getId() == contaLogada.getId()) {
                            System.out.println("Não é possivel transferir dinheiro pra si mesmo! ");
                            } else {
                                System.out.println("Qual o valor da transferencia: ");
                                double valtrans = teclado.nextDouble();
                                System.out.println("Informe a senha: ");
                                String senhatrans = teclado.next();
                                contaLogada.transferir(valtrans, senhatrans, contaDestino);
                            }
                        }
                    break;


                case 6:
                    if (contaLogada == null) {
                        System.out.println("Login necessario! ");
                    } else {
                        contaLogada.mostrarsaldo();
                    }
                    break;
                case 7:
                    banco.listarContas();
                    break;
                case 8:
                    if (contaLogada == null) {
                        System.out.println("È necessario fazer Login primero! ");
                    } else {
                        System.out.println("Informe sua senha atual: ");
                        String senatual = teclado.next();
                        System.out.println("Digite a nova senha: ");
                        String novasen = teclado.next();
                        contaLogada.alterarSenha(senatual, novasen);
                    }
                    break;
                case 9:
                    if (contaLogada == null) {
                        System.out.println("È necessario fazer Login primeiro! ");
                    } else {
                        banco.removerConta(contaLogada.getId());
                        contaLogada = null;
                    }
                    break;
                case 10:
                    if (contaLogada != null) {
                        System.out.println("Logout Realizado! ");
                        contaLogada = null;
                    }
                    break;
                case 11:
                    rodando = false;
                    System.out.println("Obrigado pela preferencia, Ate a proxima! ");
                    break;

                default:
                    System.out.println("Opção invalida! ");
            }
        }
        teclado.close();
    }
    public static void criarContasInicias (Banco banco) {
        Conta conta00 = new Conta(900350552,"palmeiras2211" , "adrinao" , 5000);
        Conta conta01 = new Conta(900553394, "dino123" , "cabeção du corre" , 500);
        banco.adicionarConta(conta00);
        banco.adicionarConta(conta01);
    }

    }
