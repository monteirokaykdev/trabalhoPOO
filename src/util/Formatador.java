package util;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import exception.RegraNegocioException;

/** Conversões entre texto digitado e tipos do domínio. */
public final class Formatador {
    private static final Locale BR = Locale.forLanguageTag("pt-BR");

    private Formatador() {
    }

    public static Date paraData(String texto) {
        String valor = Validador.obrigatorio(texto, "Data");
        if (valor.matches("\\d{2}/\\d{2}/\\d{4}")) {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            formato.setLenient(false);
            Date data = formato.parse(valor, new ParsePosition(0));
            if (data != null) {
                return data;
            }
        }
        throw new RegraNegocioException("Data inválida: \"" + valor + "\". Use dd/mm/aaaa.");
    }

    public static String data(Date data) {
        return new SimpleDateFormat("dd/MM/yyyy").format(data);
    }

    /** Aceita "1234,56", "1.234,56", "1.234" e "1234.56". */
    public static double paraValor(String texto) {
        String valor = Validador.obrigatorio(texto, "Valor").replace("R$", "").trim();
        if (valor.contains(",") || valor.matches("\\d{1,3}(\\.\\d{3})+")) {
            valor = valor.replace(".", "").replace(',', '.');
        }
        if (!valor.matches("\\d+(\\.\\d{1,2})?")) {
            throw new RegraNegocioException("Valor inválido: \"" + texto + "\".");
        }
        return Double.parseDouble(valor);
    }

    public static String moeda(double valor) {
        return String.format(BR, "R$ %,.2f", valor);
    }
}
