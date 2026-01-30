package br.com.gestorativos.repository;

import br.com.gestorativos.model.Transacao;
import br.com.gestorativos.util.LocalDateTimeAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class TransacaoRepository {
    
    private static final String ARQUIVO_DADOS = "data/carteira.json";
    private final Gson gson;
    private List<Transacao> transacoes;
    
    public TransacaoRepository() {
        this.gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();
        this.transacoes = carregarTransacoes();
    }
    
    public void salvar(Transacao transacao) {
        transacoes.add(transacao);
        salvarTransacoes();
    }
    
    public List<Transacao> listarTodas() {
        return new ArrayList<>(transacoes);
    }
    
    public List<Transacao> buscarPorAtivo(String simbolo) {
        return transacoes.stream()
            .filter(t -> t.getSimboloAtivo().equalsIgnoreCase(simbolo))
            .collect(Collectors.toList());
    }
    
    public List<Transacao> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return transacoes.stream()
            .filter(t -> !t.getDataHora().isBefore(inicio) 
                      && !t.getDataHora().isAfter(fim))
            .collect(Collectors.toList());
    }
    
    private List<Transacao> carregarTransacoes() {
        File arquivo = new File(ARQUIVO_DADOS);
        if (!arquivo.exists()) {
            return new ArrayList<>();
        }
        
        try (Reader reader = new FileReader(arquivo)) {
            Type tipoLista = new TypeToken<List<Transacao>>(){}.getType();
            List<Transacao> transacoesCarregadas = gson.fromJson(reader, tipoLista);
            return transacoesCarregadas != null ? transacoesCarregadas : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Erro ao carregar transações: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    private void salvarTransacoes() {
        File diretorio = new File("data");
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }
        
        try (Writer writer = new FileWriter(ARQUIVO_DADOS)) {
            gson.toJson(transacoes, writer);
        } catch (IOException e) {
            System.err.println("Erro ao salvar transações: " + e.getMessage());
        }
    }
}