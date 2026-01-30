package br.com.gestorativos.model;

public enum TipoTransacao {
    COMPRA("C"),
    VENDA("V");

    private final String codigo;

    TipoTransacao(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}