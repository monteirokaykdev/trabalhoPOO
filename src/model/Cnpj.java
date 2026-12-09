package model;

import java.io.Serializable;

import exception.RegraNegocioException;
import util.Validador;

/** CNPJ numérico ou alfanumérico (12 posições A-Z/0-9 e 2 dígitos verificadores). */
public final class Cnpj implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String numero;

    public Cnpj(String texto) {
        String s = Validador.obrigatorio(texto, "CNPJ").replaceAll("[./\\-\\s]", "").toUpperCase();
        if (!s.matches("[0-9A-Z]{12}\\d{2}") || s.chars().distinct().count() == 1
                || digito(s, 12) != s.charAt(12) - '0'
                || digito(s, 13) != s.charAt(13) - '0') {
            throw new RegraNegocioException("CNPJ inválido: " + texto);
        }
        this.numero = s;
    }

    private static int digito(String s, int quantidade) {
        int soma = 0;
        int peso = 2;
        for (int i = quantidade - 1; i >= 0; i--) {
            soma += (s.charAt(i) - '0') * peso;
            peso = peso == 9 ? 2 : peso + 1;
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Cnpj c && numero.equals(c.numero));
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    @Override
    public String toString() {
        return numero.replaceFirst("(.{2})(.{3})(.{3})(.{4})(.{2})", "$1.$2.$3/$4-$5");
    }
}
