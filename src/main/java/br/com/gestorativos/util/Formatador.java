package br.com.gestorativos.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Formatador {
    
    private static final Locale LOCALE_BR = new Locale("pt", "BR");
    private static final NumberFormat FORMATADOR_MOEDA = 
        NumberFormat.getCurrencyInstance(LOCALE_BR);
    private static final NumberFormat FORMATADOR_PERCENTUAL = 
        NumberFormat.getPercentInstance(LOCALE_BR);
    private static final DateTimeFormatter FORMATADOR_DATA = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    static {
        FORMATADOR_PERCENTUAL.setMaximumFractionDigits(2);
        FORMATADOR_PERCENTUAL.setMinimumFractionDigits(2);
    }
    
    public static String formatarMoeda(BigDecimal valor) {
        if (valor == null) return "R$ 0,00";
        return FORMATADOR_MOEDA.format(valor);
    }
    
    public static String formatarPercentual(BigDecimal percentual) {
        if (percentual == null) return "0,00%";
        return FORMATADOR_PERCENTUAL.format(percentual.divide(new BigDecimal("100")));
    }
    
    public static String formatarData(LocalDateTime data) {
        if (data == null) return "";
        return data.format(FORMATADOR_DATA);
    }
    
    public static String formatarQuantidade(BigDecimal quantidade) {
        if (quantidade == null) return "0";
        return quantidade.stripTrailingZeros().toPlainString();
    }
}