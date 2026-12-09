package util;

import exception.RegraNegocioException;

public final class Validador {
    private Validador() {
    }

    public static String obrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new RegraNegocioException("O campo \"" + campo + "\" é obrigatório.");
        }
        return valor.trim();
    }

    public static <T> T obrigatorio(T valor, String campo) {
        if (valor == null) {
            throw new RegraNegocioException("O campo \"" + campo + "\" é obrigatório.");
        }
        return valor;
    }
}
