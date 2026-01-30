package br.com.gestorativos.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transacao {
    private String id;
    private String simboloAtivo;
    private LocalDateTime dataHora;
    private TipoTransacao tipo; // COMPRA ou VENDA
    private BigDecimal quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal valorTotal;
    private BigDecimal taxaCorretagem;

    public Transacao(String simboloAtivo, TipoTransacao tipo, 
                     BigDecimal quantidade, BigDecimal precoUnitario) {
        this.id = java.util.UUID.randomUUID().toString();
        this.simboloAtivo = simboloAtivo != null ? simboloAtivo.toUpperCase() : "";
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.quantidade = quantidade != null ? quantidade : BigDecimal.ZERO;
        this.precoUnitario = precoUnitario != null ? precoUnitario : BigDecimal.ZERO;
        this.valorTotal = this.quantidade.multiply(this.precoUnitario);
        this.taxaCorretagem = BigDecimal.ZERO;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getSimboloAtivo() {
        return simboloAtivo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public BigDecimal getTaxaCorretagem() {
        return taxaCorretagem;
    }

    // Setters com validações
    public void setId(String id) {
        this.id = id != null ? id : java.util.UUID.randomUUID().toString();
    }

    public void setSimboloAtivo(String simboloAtivo) {
        this.simboloAtivo = simboloAtivo != null ? simboloAtivo.toUpperCase() : "";
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora != null ? dataHora : LocalDateTime.now();
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade != null ? quantidade : BigDecimal.ZERO;
        this.valorTotal = this.quantidade.multiply(this.precoUnitario);
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario != null ? precoUnitario : BigDecimal.ZERO;
        this.valorTotal = this.quantidade.multiply(this.precoUnitario);
    }

    public void setTaxaCorretagem(BigDecimal taxaCorretagem) {
        this.taxaCorretagem = taxaCorretagem != null ? taxaCorretagem : BigDecimal.ZERO;
    }

    // Métodos de negócio
    public BigDecimal calcularValorLiquido() {
        return valorTotal.subtract(taxaCorretagem);
    }

    // equals, hashCode e toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transacao transacao = (Transacao) o;
        return Objects.equals(id, transacao.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "id='" + id + '\'' +
                ", simboloAtivo='" + simboloAtivo + '\'' +
                ", dataHora=" + dataHora +
                ", tipo=" + tipo +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                ", valorTotal=" + valorTotal +
                ", taxaCorretagem=" + taxaCorretagem +
                '}';
    }
}