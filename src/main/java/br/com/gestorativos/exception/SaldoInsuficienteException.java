package br.com.gestorativos.exception;

import java.math.BigDecimal;

public class SaldoInsuficienteException extends RuntimeException {
    private final String simboloAtivo;
    private final BigDecimal quantidadeDisponivel;
    private final BigDecimal quantidadeSolicitada;

    public SaldoInsuficienteException(String simboloAtivo, 
                                     BigDecimal quantidadeDisponivel,
                                     BigDecimal quantidadeSolicitada) {
        super(String.format(
            "Saldo insuficiente para %s. Disponível: %s, Solicitado: %s",
            simboloAtivo, quantidadeDisponivel, quantidadeSolicitada
        ));
        this.simboloAtivo = simboloAtivo;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.quantidadeSolicitada = quantidadeSolicitada;
    }

    // Getters específicos para logs e relatórios
    public String getSimboloAtivo() {
        return simboloAtivo;
    }

    public BigDecimal getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public BigDecimal getQuantidadeSolicitada() {
        return quantidadeSolicitada;
    }
}