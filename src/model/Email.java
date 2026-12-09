package model;

import java.io.Serializable;

import exception.RegraNegocioException;
import util.Validador;

public final class Email implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String endereco;

    public Email(String texto) {
        String valor = Validador.obrigatorio(texto, "E-mail");
        if (!valor.matches("[\\w.+\\-]+@[\\w\\-]+(\\.[\\w\\-]+)+")) {
            throw new RegraNegocioException("E-mail inválido: " + valor);
        }
        this.endereco = valor;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Email e && endereco.equalsIgnoreCase(e.endereco));
    }

    @Override
    public int hashCode() {
        return endereco.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return endereco;
    }
}
