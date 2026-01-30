package br.com.gestorativos.service;

import br.com.gestorativos.model.Ativo;
import br.com.gestorativos.model.Transacao;
import br.com.gestorativos.model.TipoTransacao;
import br.com.gestorativos.exception.SaldoInsuficienteException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class CalculadoraFinanceira {
    
    private static final int SCALE = 4;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_EVEN;
    
    /**
     * Calcula o preço médio ponderado de um ativo
     * Fórmula: PM = Σ(Quantidade_i × Preço_i) / Σ Quantidade_i
     */
    public static BigDecimal calcularPrecoMedio(List<Transacao> transacoes) {
        if (transacoes == null || transacoes.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal somaQuantidadePreco = transacoes.stream()
            .filter(t -> t.getTipo() == TipoTransacao.COMPRA)
            .map(t -> t.getQuantidade().multiply(t.getPrecoUnitario()))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        BigDecimal somaQuantidade = transacoes.stream()
            .filter(t -> t.getTipo() == TipoTransacao.COMPRA)
            .map(Transacao::getQuantidade)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        if (somaQuantidade.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        return somaQuantidadePreco.divide(somaQuantidade, SCALE, ROUNDING_MODE);
    }
    
    /**
     * Calcula o ROI (Return on Investment)
     * Fórmula: ((Valor Atual - Valor Investido) / Valor Investido) * 100
     */
    public static BigDecimal calcularROI(BigDecimal valorInvestido, 
                                        BigDecimal valorAtual) {
        if (valorInvestido.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal diferenca = valorAtual.subtract(valorInvestido);
        return diferenca.divide(valorInvestido, SCALE, ROUNDING_MODE)
                       .multiply(new BigDecimal("100"));
    }
    
    /**
     * Calcula o lucro/prejuízo total
     */
    public static BigDecimal calcularLucroPrejuizo(BigDecimal valorInvestido,
                                                  BigDecimal valorAtual) {
        return valorAtual.subtract(valorInvestido);
    }
    
    /**
     * Valida se há quantidade suficiente para venda
     */
    public static void validarVenda(Ativo ativo, BigDecimal quantidadeVenda) {
        if (ativo.getQuantidadeTotal().compareTo(quantidadeVenda) < 0) {
            throw new SaldoInsuficienteException(
                ativo.getSimbolo(),
                ativo.getQuantidadeTotal(),
                quantidadeVenda
            );
        }
    }
    
    /**
     * Calcula a composição percentual de um ativo na carteira
     */
    public static BigDecimal calcularPercentualCarteira(BigDecimal valorAtivo,
                                                       BigDecimal valorTotalCarteira) {
        if (valorTotalCarteira.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        return valorAtivo.divide(valorTotalCarteira, SCALE, ROUNDING_MODE)
                        .multiply(new BigDecimal("100"));
    }
}