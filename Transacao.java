public class Transacao {
    private String descricao;
    private double valor;
    private String tipo;
    private String categoria;

    public Transacao(String descricao, double valor, String tipo, String categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoria = categoria;
    }

    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public String getTipo() { return tipo; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return "[" + tipo.toUpperCase() + "] " + descricao + " - R$" + valor + " (" + categoria + ")";
    }
}
