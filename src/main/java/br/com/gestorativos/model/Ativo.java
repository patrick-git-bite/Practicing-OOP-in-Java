package br.com.gestorativos.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Ativo {
    private String simbolo;
    private String nome;
    private TipoAtivo tipo; // ACAO, CRIPTO, FII, etc.
    private BigDecimal quantidadeTotal;
    private BigDecimal precoMedio;
    private BigDecimal valorInvestido;

    public Ativo(String simbolo, String nome, TipoAtivo tipo) {
        this.simbolo = simbolo != null ? simbolo.toUpperCase() : "";
        this.nome = nome;
        this.tipo = tipo;
        this.quantidadeTotal = BigDecimal.ZERO;
        this.precoMedio = BigDecimal.ZERO;
        this.valorInvestido = BigDecimal.ZERO;
    }

    // Getters
    public String getSimbolo() {
        return simbolo;
    }

    public String getNome() {
        return nome;
    }

    public TipoAtivo getTipo() {
        return tipo;
    }

    public BigDecimal getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public BigDecimal getPrecoMedio() {
        return precoMedio;
    }

    public BigDecimal getValorInvestido() {
        return valorInvestido;
    }

    // Setters com validações
    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo != null ? simbolo.toUpperCase() : "";
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTipo(TipoAtivo tipo) {
        this.tipo = tipo;
    }

    public void setQuantidadeTotal(BigDecimal quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal != null ? quantidadeTotal : BigDecimal.ZERO;
    }

    public void setPrecoMedio(BigDecimal precoMedio) {
        this.precoMedio = precoMedio != null ? precoMedio : BigDecimal.ZERO;
    }

    public void setValorInvestido(BigDecimal valorInvestido) {
        this.valorInvestido = valorInvestido != null ? valorInvestido : BigDecimal.ZERO;
    }

    // equals, hashCode e toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ativo ativo = (Ativo) o;
        return Objects.equals(simbolo, ativo.simbolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(simbolo);
    }

    @Override
    public String toString() {
        return "Ativo{" +
                "simbolo='" + simbolo + '\'' +
                ", nome='" + nome + '\'' +
                ", tipo=" + tipo +
                ", quantidadeTotal=" + quantidadeTotal +
                ", precoMedio=" + precoMedio +
                ", valorInvestido=" + valorInvestido +
                '}';
    }
}