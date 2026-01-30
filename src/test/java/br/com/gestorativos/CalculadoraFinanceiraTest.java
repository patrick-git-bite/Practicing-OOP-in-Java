package br.com.gestorativos; // CORRIGIDO: removido .service

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import br.com.gestorativos.model.Transacao;
import br.com.gestorativos.model.TipoTransacao;
import br.com.gestorativos.service.CalculadoraFinanceira; // CORRIGIDO: import adicionado

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFinanceiraTest {
    
    @Test
    void testCalcularPrecoMedio() {
        // Arrange
        Transacao compra1 = new Transacao("PETR4", TipoTransacao.COMPRA, 
            new BigDecimal("100"), new BigDecimal("20.00"));
        Transacao compra2 = new Transacao("PETR4", TipoTransacao.COMPRA, 
            new BigDecimal("50"), new BigDecimal("30.00"));
        
        List<Transacao> transacoes = Arrays.asList(compra1, compra2);
        
        // Act
        BigDecimal precoMedio = CalculadoraFinanceira.calcularPrecoMedio(transacoes);
        
        // Assert
        BigDecimal esperado = new BigDecimal("23.3333"); // (100*20 + 50*30) / 150
        assertEquals(esperado, precoMedio);
    }
    
    @Test
    void testCalcularROI() {
        // Arrange
        BigDecimal valorInvestido = new BigDecimal("1000.00");
        BigDecimal valorAtual = new BigDecimal("1500.00");
        
        // Act
        BigDecimal roi = CalculadoraFinanceira.calcularROI(valorInvestido, valorAtual);
        
        // Assert
        BigDecimal esperado = new BigDecimal("50.0000"); // ((1500-1000)/1000)*100
        assertEquals(esperado, roi);
    }
}