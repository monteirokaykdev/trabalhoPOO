package model;

import java.io.Serializable;

import exception.RegraNegocioException;
import util.Validador;

public final class Cpf implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String numero;

    public Cpf(String texto) {
        String digitos = Validador.obrigatorio(texto, "CPF").replaceAll("[.\\-\\s]", "");
        if (!digitos.matches("\\d{11}") || digitos.chars().distinct().count() == 1
                || digito(digitos, 9) != digitos.charAt(9) - '0'
                || digito(digitos, 10) != digitos.charAt(10) - '0') {
            throw new RegraNegocioException("CPF inválido: " + texto);
        }
        this.numero = digitos;
    }

    private static int digito(String s, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += (s.charAt(i) - '0') * (quantidade + 1 - i);
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Cpf c && numero.equals(c.numero));
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    @Override
    public String toString() {
        return numero.replaceFirst("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }
}
