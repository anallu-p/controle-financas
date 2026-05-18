public class Main {
    public static void main(String[] args) {
        ControleFinancas gerenciador = new ControleFinancas();

        gerenciador.adicionarRenda("Salário", 2500.00);
        gerenciador.adicionarRenda("Freelance", 800.00);
        gerenciador.adicionarDespesa("Aluguel", 900.00);
        gerenciador.adicionarDespesa("Mercado", 350.00);
        gerenciador.adicionarDespesa("Internet", 100.00);

        System.out.println("\n--- LISTA DE TRANSACOES ---");
        gerenciador.listarTransacoes();

        gerenciador.mostrarSaldo();
    }
}