package br.com.gestorativos.exception;

import java.math.BigDecimal;

public class DadosInvalidosException extends IllegalArgumentException {
    
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
    
    public static void validarQuantidade(BigDecimal quantidade) {
        if (quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DadosInvalidosException("Quantidade deve ser maior que zero");
        }
    }
    
    public static void validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DadosInvalidosException("Preço deve ser maior que zero");
        }
    }
}