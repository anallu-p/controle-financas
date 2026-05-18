import java.util.ArrayList;
import java.util.List;

public class ControleFinancas {
    private List<Transacao> transacoes = new ArrayList<>();

    public void adicionarRenda(String descricao, double valor) {
        transacoes.add(new Transacao(descricao, valor, "renda", "geral"));
        System.out.println("Renda adicionada!");
    }

    public void adicionarDespesa(String descricao, double valor) {
        transacoes.add(new Transacao(descricao, valor, "despesa", "geral"));
        System.out.println("Despesa adicionada!");
    }

    public void listarTransacoes() {
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transacao encontrada.");
            return;
        }
        for (Transacao t : transacoes) {
            System.out.println(t);
        }
    }

    public void mostrarSaldo() {
        double saldo = 0;
        for (Transacao t : transacoes) {
            if (t.getTipo().equals("renda")) saldo += t.getValor();
            else saldo -= t.getValor();
        }
        System.out.println("Saldo atual: R$" + saldo);
    }
}