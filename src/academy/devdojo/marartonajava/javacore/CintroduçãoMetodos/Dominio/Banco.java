package academy.devdojo.marartonajava.javacore.CintroduçãoMetodos.Dominio;

import java.util.ArrayList;

public class Banco {
    private ArrayList<Conta> contasBanco = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        contasBanco.add(conta);
    }

    public void listarContas() {
        if (contasBanco.isEmpty()) {
            System.out.println("Nenhuma conta encontrada! ");
        } else {
            for (int i = 0; i < contasBanco.size(); i++) {
                System.out.println(contasBanco.get(i));
            }
        }
    }

    public void removerConta(int id) {
        Conta conta = buscarConta(id);
        if (conta == null) {
            System.out.println("Conta não encontrada! ");
        } else {
            contasBanco.remove(conta);
            System.out.println("Conta removida com sucesso! ");
        }

    }

    public Conta buscarConta(int id) {
        for (int i = 0; i < contasBanco.size(); i++) {
            if (contasBanco.get(i).getId() == id) {
                return contasBanco.get(i);
            }
        }
        return null;
    }
}