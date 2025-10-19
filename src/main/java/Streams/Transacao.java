package Streams;

public class Transacao {
    String cliente;
    double valor;
    String categoria;

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Transacao(String cliente, double valor, String categoria) {
        this.cliente = cliente;
        this.valor = valor;
        this.categoria = categoria;
    }
}
