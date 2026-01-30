package br.com.gestorativos;

import br.com.gestorativos.model.*;
import br.com.gestorativos.repository.*;
import br.com.gestorativos.service.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    private static GestorCarteira gestor;
    private static TransacaoRepository repository;
    
    public static void main(String[] args) {
        inicializarSistema();
        exibirMenuPrincipal();
    }
    
    private static void inicializarSistema() {
        System.out.println("=========================================");
        System.out.println("🏦 INICIALIZANDO SISTEMA...");
        System.out.println("=========================================");
        
        try {
            repository = new TransacaoRepository();
            gestor = new GestorCarteira(repository);
            System.out.println("✅ Sistema carregado com sucesso!");
            System.out.println("📊 Transações carregadas: " + repository.listarTodas().size());
        } catch (Exception e) {
            System.err.println("❌ Erro ao inicializar sistema: " + e.getMessage());
            System.exit(1);
        }
    }
    
    private static void exibirMenuPrincipal() {
        while (true) {
            System.out.println("\n=========================================");
            System.out.println("🏦 GESTOR DE ATIVOS FINANCEIROS - MENU");
            System.out.println("=========================================");
            System.out.println("1. 📈 Registrar Nova Transação");
            System.out.println("2. 📊 Ver Carteira de Ativos");
            System.out.println("3. 💰 Calcular ROI de um Ativo");
            System.out.println("4. 🧮 Calcular Preço Médio");
            System.out.println("5. 📋 Ver Histórico de Transações");
            System.out.println("6. 📊 Gerar Relatório Completo");
            System.out.println("7. 🔍 Buscar Transações por Ativo");
            System.out.println("8. 📅 Buscar Transações por Período");
            System.out.println("9. 🧪 Testes Financeiros");
            System.out.println("0. ❌ Sair do Sistema");
            System.out.println("=========================================");
            System.out.print("👉 Escolha uma opção (0-9): ");
            
            try {
                int opcao = Integer.parseInt(scanner.nextLine());
                
                switch (opcao) {
                    case 1: registrarTransacao(); break;
                    case 2: verCarteira(); break;
                    case 3: calcularROIAtivo(); break;
                    case 4: calcularPrecoMedio(); break;
                    case 5: verHistorico(); break;
                    case 6: gerarRelatorio(); break;
                    case 7: buscarPorAtivo(); break;
                    case 8: buscarPorPeriodo(); break;
                    case 9: testesFinanceiros(); break;
                    case 0: sairSistema(); return;
                    default: System.out.println("❌ Opção inválida! Digite 0-9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite apenas números!");
            } catch (Exception e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }
    }
    
    private static void registrarTransacao() {
        System.out.println("\n📈 REGISTRAR NOVA TRANSAÇÃO");
        System.out.println("---------------------------");
        
        try {
            System.out.print("Digite o símbolo do ativo (ex: PETR4, VALE3): ");
            String simbolo = scanner.nextLine().toUpperCase();
            
            System.out.print("Tipo (1-COMPRA / 2-VENDA): ");
            int tipoInt = Integer.parseInt(scanner.nextLine());
            TipoTransacao tipo = (tipoInt == 1) ? TipoTransacao.COMPRA : TipoTransacao.VENDA;
            
            System.out.print("Quantidade (ex: 100): ");
            BigDecimal quantidade = new BigDecimal(scanner.nextLine());
            
            System.out.print("Preço unitário (ex: 25.50): R$ ");
            BigDecimal preco = new BigDecimal(scanner.nextLine());
            
            Transacao transacao = gestor.registrarTransacao(simbolo, tipo, quantidade, preco);
            
            System.out.println("\n✅ TRANSAÇÃO REGISTRADA COM SUCESSO!");
            System.out.println("ID: " + transacao.getId());
            System.out.println("Ativo: " + transacao.getSimboloAtivo());
            System.out.println("Tipo: " + transacao.getTipo());
            System.out.println("Quantidade: " + transacao.getQuantidade());
            System.out.println("Preço: R$ " + transacao.getPrecoUnitario());
            System.out.println("Valor Total: R$ " + transacao.getValorTotal());
            System.out.println("Data/Hora: " + formatarData(transacao.getDataHora()));
            
        } catch (Exception e) {
            System.out.println("❌ Erro ao registrar transação: " + e.getMessage());
        }
    }
    
    private static void verCarteira() {
        System.out.println("\n📊 SUA CARTEIRA DE ATIVOS");
        System.out.println("-------------------------");
        
        List<Ativo> ativos = gestor.listarAtivos();
        
        if (ativos.isEmpty()) {
            System.out.println("📭 Sua carteira está vazia. Registre uma transação!");
            return;
        }
        
        System.out.println("Total de ativos: " + ativos.size());
        System.out.println("\n┌─────────────────────────────────────────────────────────────┐");
        System.out.println("│ ATIVO      │ QUANTIDADE │ PREÇO MÉDIO │ VALOR INVESTIDO │");
        System.out.println("├─────────────────────────────────────────────────────────────┤");
        
        BigDecimal valorTotalInvestido = BigDecimal.ZERO;
        for (Ativo ativo : ativos) {
            System.out.printf("│ %-10s │ %10s │ %11s │ %15s │\n",
                ativo.getSimbolo(),
                ativo.getQuantidadeTotal(),
                "R$ " + ativo.getPrecoMedio(),
                "R$ " + ativo.getValorInvestido());
            valorTotalInvestido = valorTotalInvestido.add(ativo.getValorInvestido());
        }
        
        System.out.println("└─────────────────────────────────────────────────────────────┘");
        System.out.println("💰 VALOR TOTAL INVESTIDO: R$ " + valorTotalInvestido);
    }
    
    private static void calcularROIAtivo() {
        System.out.println("\n💰 CALCULAR ROI DE UM ATIVO");
        System.out.println("---------------------------");
        
        System.out.print("Digite o símbolo do ativo: ");
        String simbolo = scanner.nextLine().toUpperCase();
        
        Ativo ativo = gestor.buscarAtivo(simbolo);
        if (ativo == null) {
            System.out.println("❌ Ativo não encontrado na carteira!");
            return;
        }
        
        System.out.print("Digite o preço atual do ativo: R$ ");
        BigDecimal precoAtual = new BigDecimal(scanner.nextLine());
        
        BigDecimal valorAtual = ativo.getQuantidadeTotal().multiply(precoAtual);
        BigDecimal roi = valorAtual.subtract(ativo.getValorInvestido())
                                  .divide(ativo.getValorInvestido(), 4, java.math.RoundingMode.HALF_UP)
                                  .multiply(new BigDecimal("100"));
        
        System.out.println("\n📈 RESULTADO DO ROI:");
        System.out.println("Ativo: " + ativo.getSimbolo());
        System.out.println("Quantidade: " + ativo.getQuantidadeTotal());
        System.out.println("Valor Investido: R$ " + ativo.getValorInvestido());
        System.out.println("Preço Médio: R$ " + ativo.getPrecoMedio());
        System.out.println("Preço Atual: R$ " + precoAtual);
        System.out.println("Valor Atual: R$ " + valorAtual);
        System.out.println("Lucro/Prejuízo: R$ " + valorAtual.subtract(ativo.getValorInvestido()));
        System.out.println("ROI: " + roi + "%");
    }
    
    private static void calcularPrecoMedio() {
        System.out.println("\n🧮 CALCULAR PREÇO MÉDIO");
        System.out.println("----------------------");
        
        System.out.print("Digite o símbolo do ativo: ");
        String simbolo = scanner.nextLine().toUpperCase();
        
        List<Transacao> transacoes = repository.buscarPorAtivo(simbolo);
        if (transacoes.isEmpty()) {
            System.out.println("❌ Nenhuma transação encontrada para este ativo!");
            return;
        }
        
        BigDecimal precoMedio = CalculadoraFinanceira.calcularPrecoMedio(transacoes);
        
        System.out.println("\n📊 RESULTADO:");
        System.out.println("Ativo: " + simbolo);
        System.out.println("Total de transações: " + transacoes.size());
        System.out.println("Preço Médio: R$ " + precoMedio);
        
        System.out.println("\n📋 Transações:");
        for (Transacao t : transacoes) {
            System.out.printf("  %s | %s | %s x R$ %s = R$ %s\n",
                formatarData(t.getDataHora()),
                t.getTipo(),
                t.getQuantidade(),
                t.getPrecoUnitario(),
                t.getValorTotal());
        }
    }
    
    private static void verHistorico() {
        System.out.println("\n📋 HISTÓRICO DE TRANSAÇÕES");
        System.out.println("-------------------------");
        
        List<Transacao> transacoes = repository.listarTodas();
        
        if (transacoes.isEmpty()) {
            System.out.println("📭 Nenhuma transação registrada.");
            return;
        }
        
        System.out.println("Total de transações: " + transacoes.size());
        System.out.println("\n┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│ DATA/HORA          │ ATIVO  │ TIPO   │ QUANT. │ PREÇO   │ VALOR TOTAL │");
        System.out.println("├─────────────────────────────────────────────────────────────────────────┤");
        
        for (Transacao t : transacoes) {
            System.out.printf("│ %-17s │ %-6s │ %-6s │ %6s │ %7s │ %11s │\n",
                formatarData(t.getDataHora()),
                t.getSimboloAtivo(),
                t.getTipo(),
                t.getQuantidade(),
                "R$ " + t.getPrecoUnitario(),
                "R$ " + t.getValorTotal());
        }
        
        System.out.println("└─────────────────────────────────────────────────────────────────────────┘");
    }
    
    private static void gerarRelatorio() {
        System.out.println("\n📊 GERAR RELATÓRIO COMPLETO");
        System.out.println("---------------------------");
        
        System.out.print("Digite o preço atual médio da carteira: R$ ");
        BigDecimal precoAtual = new BigDecimal(scanner.nextLine());
        
        Map<String, Object> relatorio = gestor.gerarRelatorioPerformance(precoAtual);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📈 RELATÓRIO DE PERFORMANCE DA CARTEIRA");
        System.out.println("=".repeat(50));
        
        System.out.println("\n💰 VALORES TOTAIS:");
        System.out.println("Valor Total Investido: R$ " + relatorio.get("valorTotalInvestido"));
        System.out.println("Valor Total Atual: R$ " + relatorio.get("valorTotalAtual"));
        System.out.println("Lucro/Prejuízo Total: R$ " + relatorio.get("lucroPrejuizoTotal"));
        System.out.println("ROI Total: " + relatorio.get("roiTotal") + "%");
        
        System.out.println("\n📊 COMPOSIÇÃO DA CARTEIRA:");
        @SuppressWarnings("unchecked")
            Map<String, BigDecimal> composicao = (Map<String, BigDecimal>) relatorio.get("composicaoCarteira");
        for (Map.Entry<String, BigDecimal> entry : composicao.entrySet()) {
            System.out.printf("  %s: %s%%\n", entry.getKey(), entry.getValue());
        }
        
        System.out.println("\n✅ Relatório gerado com sucesso!");
    }
    
    private static void buscarPorAtivo() {
        System.out.print("\n🔍 Digite o símbolo do ativo: ");
        String simbolo = scanner.nextLine().toUpperCase();
        
        List<Transacao> transacoes = repository.buscarPorAtivo(simbolo);
        
        if (transacoes.isEmpty()) {
            System.out.println("❌ Nenhuma transação encontrada para " + simbolo);
            return;
        }
        
        System.out.println("\n📋 Transações de " + simbolo + ":");
        System.out.println("Total: " + transacoes.size());
        
        for (Transacao t : transacoes) {
            System.out.printf("  [%s] %s | %s x R$ %s = R$ %s\n",
                t.getId().substring(0, 8),
                formatarData(t.getDataHora()),
                t.getTipo(),
                t.getQuantidade(),
                t.getPrecoUnitario(),
                t.getValorTotal());
        }
    }
    
    private static void buscarPorPeriodo() {
        System.out.println("\n📅 BUSCAR TRANSAÇÕES POR PERÍODO");
        System.out.println("--------------------------------");
        
        try {
            System.out.print("Data inicial (YYYY-MM-DD): ");
            String dataInicioStr = scanner.nextLine() + "T00:00:00";
            LocalDateTime inicio = LocalDateTime.parse(dataInicioStr);
            
            System.out.print("Data final (YYYY-MM-DD): ");
            String dataFimStr = scanner.nextLine() + "T23:59:59";
            LocalDateTime fim = LocalDateTime.parse(dataFimStr);
            
            List<Transacao> transacoes = repository.buscarPorPeriodo(inicio, fim);
            
            System.out.println("\n📋 Transações no período:");
            System.out.println("De: " + formatarData(inicio) + " até: " + formatarData(fim));
            System.out.println("Total: " + transacoes.size());
            
            for (Transacao t : transacoes) {
                System.out.printf("  %s | %s | %s | %s x R$ %s\n",
                    formatarData(t.getDataHora()),
                    t.getSimboloAtivo(),
                    t.getTipo(),
                    t.getQuantidade(),
                    t.getPrecoUnitario());
            }
            
        } catch (Exception e) {
            System.out.println("❌ Formato de data inválido! Use YYYY-MM-DD");
        }
    }
    
    private static void testesFinanceiros() {
        System.out.println("\n🧪 TESTES FINANCEIROS AVANÇADOS");
        System.out.println("-------------------------------");
        
        System.out.println("1. Teste de BigDecimal");
        System.out.println("2. Cálculo de Juros Compostos");
        System.out.println("3. Comparação de Investimentos");
        System.out.print("👉 Escolha o teste: ");
        
        int teste = Integer.parseInt(scanner.nextLine());
        
        switch (teste) {
            case 1:
                System.out.println("\n🧮 Teste de Precisão com BigDecimal:");
                BigDecimal resultadoExato = new BigDecimal("0.1")
                    .add(new BigDecimal("0.2"));
                System.out.println("0.1 + 0.2 = " + resultadoExato);
                System.out.println("✅ Sem erros de arredondamento!");
                break;
                
            case 2:
                System.out.print("\n💰 Capital inicial: R$ ");
                BigDecimal capital = new BigDecimal(scanner.nextLine());
                System.out.print("Taxa de juros mensal (%): ");
                BigDecimal taxa = new BigDecimal(scanner.nextLine())
                    .divide(new BigDecimal("100"));
                System.out.print("Número de meses: ");
                int meses = Integer.parseInt(scanner.nextLine());
                
                BigDecimal montante = capital.multiply(
                    BigDecimal.ONE.add(taxa).pow(meses)
                );
                
                System.out.println("\n📈 RESULTADO:");
                System.out.println("Capital: R$ " + capital);
                System.out.println("Taxa mensal: " + taxa.multiply(new BigDecimal("100")) + "%");
                System.out.println("Período: " + meses + " meses");
                System.out.println("Montante final: R$ " + montante);
                System.out.println("Juros acumulados: R$ " + montante.subtract(capital));
                break;
                
            case 3:
                System.out.println("\n📊 Comparando dois investimentos:");
                
                BigDecimal inv1 = new BigDecimal("10000");
                BigDecimal taxa1 = new BigDecimal("0.015"); // 1.5% ao mês
                
                BigDecimal inv2 = new BigDecimal("10000");
                BigDecimal taxa2 = new BigDecimal("0.012"); // 1.2% ao mês
                
                for (int i = 1; i <= 12; i++) {
                    BigDecimal mes1 = inv1.multiply(BigDecimal.ONE.add(taxa1).pow(i));
                    BigDecimal mes2 = inv2.multiply(BigDecimal.ONE.add(taxa2).pow(i));
                    System.out.printf("Mês %2d: R$ %10s | R$ %10s | Dif: R$ %s\n",
                        i, mes1, mes2, mes1.subtract(mes2));
                }
                break;
        }
    }
    
    private static void sairSistema() {
        System.out.println("\n=========================================");
        System.out.println("👋 OBRIGADO POR USAR O GESTOR DE ATIVOS!");
        System.out.println("✅ Todas as transações foram salvas.");
        System.out.println("📍 Arquivo: data/carteira.json");
        System.out.println("=========================================");
        scanner.close();
    }
    
    private static String formatarData(LocalDateTime data) {
        if (data == null) return "N/A";
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}