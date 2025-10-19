package Streams;

import java.math.BigDecimal;

public class Produto {

    private String nome;
    private String categoria;
    private BigDecimal valor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Produto(String nome, String categoria, BigDecimal valor) {
        this.nome = nome;
        this.categoria = categoria;
        this.valor = valor;
    }
}
