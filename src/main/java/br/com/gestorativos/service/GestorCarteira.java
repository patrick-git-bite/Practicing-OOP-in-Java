package br.com.gestorativos.service;

import br.com.gestorativos.model.*;
import br.com.gestorativos.exception.*;
import br.com.gestorativos.repository.TransacaoRepository;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class GestorCarteira {
    
    private final TransacaoRepository transacaoRepository;
    private final Map<String, Ativo> ativos;
    
    public GestorCarteira(TransacaoRepository repository) {
        this.transacaoRepository = repository;
        this.ativos = new HashMap<>();
        carregarAtivos();
    }
    
    /**
     * Registra uma nova transação
     */
    public Transacao registrarTransacao(String simbolo, TipoTransacao tipo,
                                       BigDecimal quantidade, BigDecimal precoUnitario) {
        // Validações
        DadosInvalidosException.validarQuantidade(quantidade);
        DadosInvalidosException.validarPreco(precoUnitario);
        
        // Para vendas, valida saldo
        if (tipo == TipoTransacao.VENDA) {
            Ativo ativo = ativos.get(simbolo.toUpperCase());
            if (ativo == null) {
                throw new AtivoNaoEncontradoException(simbolo);
            }
            CalculadoraFinanceira.validarVenda(ativo, quantidade);
        }
        
        // Cria e salva transação
        Transacao transacao = new Transacao(simbolo, tipo, quantidade, precoUnitario);
        transacaoRepository.salvar(transacao);
        
        // Atualiza o ativo
        atualizarAtivo(transacao);
        
        return transacao;
    }
    
    /**
     * Atualiza o preço médio e quantidade de um ativo
     */
    private void atualizarAtivo(Transacao transacao) {
        String simbolo = transacao.getSimboloAtivo();
        Ativo ativo = ativos.get(simbolo);
        
        if (ativo == null) {
            ativo = new Ativo(simbolo, simbolo, TipoAtivo.ACAO);
            ativos.put(simbolo, ativo);
        }
        
        List<Transacao> transacoesAtivo = transacaoRepository
            .buscarPorAtivo(simbolo);
        
        BigDecimal novoPrecoMedio = CalculadoraFinanceira
            .calcularPrecoMedio(transacoesAtivo);
        
        // CORREÇÃO: Use lambda em vez de method reference
        BigDecimal novaQuantidade = transacoesAtivo.stream()
            .map(t -> t.getTipo() == TipoTransacao.COMPRA 
                    ? t.getQuantidade() 
                    : t.getQuantidade().negate())
            .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
        
        // CORREÇÃO: Use lambda em vez de method reference
        BigDecimal novoValorInvestido = transacoesAtivo.stream()
            .filter(t -> t.getTipo() == TipoTransacao.COMPRA)
            .map(t -> t.getQuantidade().multiply(t.getPrecoUnitario()))
            .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
        
        ativo.setPrecoMedio(novoPrecoMedio);
        ativo.setQuantidadeTotal(novaQuantidade);
        ativo.setValorInvestido(novoValorInvestido);
    }
    
    /**
     * Gera relatório de performance
     */
    public Map<String, Object> gerarRelatorioPerformance(BigDecimal precoAtual) {
        Map<String, Object> relatorio = new HashMap<>();
        
        BigDecimal valorTotalInvestido = calcularValorTotalInvestido();
        BigDecimal valorTotalAtual = calcularValorTotalAtual(precoAtual);
        
        relatorio.put("valorTotalInvestido", valorTotalInvestido);
        relatorio.put("valorTotalAtual", valorTotalAtual);
        relatorio.put("lucroPrejuizoTotal", 
            CalculadoraFinanceira.calcularLucroPrejuizo(
                valorTotalInvestido, valorTotalAtual));
        relatorio.put("roiTotal",
            CalculadoraFinanceira.calcularROI(valorTotalInvestido, valorTotalAtual));
        
        // Composição da carteira
        Map<String, BigDecimal> composicao = new HashMap<>();
        for (Ativo ativo : ativos.values()) {
            BigDecimal valorAtualAtivo = ativo.getQuantidadeTotal()
                .multiply(precoAtual);
            BigDecimal percentual = CalculadoraFinanceira
                .calcularPercentualCarteira(valorAtualAtivo, valorTotalAtual);
            composicao.put(ativo.getSimbolo(), percentual);
        }
        
        relatorio.put("composicaoCarteira", composicao);
        relatorio.put("ativos", new ArrayList<>(ativos.values()));
        
        return relatorio;
    }
    
    private BigDecimal calcularValorTotalInvestido() {
        // CORREÇÃO: Use lambda em vez de method reference
        return ativos.values().stream()
            .map(Ativo::getValorInvestido)
            .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
    }
    
    private BigDecimal calcularValorTotalAtual(BigDecimal precoAtual) {
        // CORREÇÃO: Use lambda em vez de method reference
        return ativos.values().stream()
            .map(ativo -> ativo.getQuantidadeTotal().multiply(precoAtual))
            .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
    }
    
    private void carregarAtivos() {
        List<Transacao> todasTransacoes = transacaoRepository.listarTodas();
        
        // Agrupa transações por ativo
        Map<String, List<Transacao>> transacoesPorAtivo = todasTransacoes.stream()
            .collect(Collectors.groupingBy(Transacao::getSimboloAtivo));
        
        // Cria objetos Ativo
        for (Map.Entry<String, List<Transacao>> entry : transacoesPorAtivo.entrySet()) {
            String simbolo = entry.getKey();
            List<Transacao> transacoes = entry.getValue();
            
            BigDecimal precoMedio = CalculadoraFinanceira
                .calcularPrecoMedio(transacoes);
            
            // CORREÇÃO: Use lambda em vez de method reference
            BigDecimal quantidadeTotal = transacoes.stream()
                .map(t -> t.getTipo() == TipoTransacao.COMPRA 
                        ? t.getQuantidade() 
                        : t.getQuantidade().negate())
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
            
            // CORREÇÃO: Use lambda em vez de method reference
            BigDecimal valorInvestido = transacoes.stream()
                .filter(t -> t.getTipo() == TipoTransacao.COMPRA)
                .map(t -> t.getQuantidade().multiply(t.getPrecoUnitario()))
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
            
            Ativo ativo = new Ativo(simbolo, simbolo, TipoAtivo.ACAO);
            ativo.setPrecoMedio(precoMedio);
            ativo.setQuantidadeTotal(quantidadeTotal);
            ativo.setValorInvestido(valorInvestido);
            
            ativos.put(simbolo, ativo);
        }
    }
    
    // Métodos adicionais mencionados no comentário
    public Ativo buscarAtivo(String simbolo) {
        return ativos.get(simbolo.toUpperCase());
    }
    
    public List<Ativo> listarAtivos() {
        return new ArrayList<>(ativos.values());
    }
    
    public boolean existeAtivo(String simbolo) {
        return ativos.containsKey(simbolo.toUpperCase());
    }
}