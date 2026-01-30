package br.com.gestorativos.exception;

public class AtivoNaoEncontradoException extends RuntimeException {
    private final String simboloAtivo;

    public AtivoNaoEncontradoException(String simboloAtivo) {
        super("Ativo não encontrado: " + simboloAtivo);
        this.simboloAtivo = simboloAtivo;
    }

    public String getSimboloAtivo() {
        return simboloAtivo;
    }
}