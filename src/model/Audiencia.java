package model;

import java.io.Serializable;
import java.util.Date;

import util.Formatador;
import util.Validador;

/** Parte de um Processo (composição): só o Processo a instancia. */
public class Audiencia implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Date data;
    private final String recomendacao;
    private final Advogado advogado;

    Audiencia(Date data, Advogado advogado, String recomendacao) {
        this.data = new Date(Validador.obrigatorio(data, "Data").getTime());
        this.advogado = Validador.obrigatorio(advogado, "Advogado");
        this.recomendacao = Validador.obrigatorio(recomendacao, "Recomendação");
    }

    public Date getData() {
        return new Date(data.getTime());
    }

    public String getRecomendacao() {
        return recomendacao;
    }

    public Advogado getAdvogado() {
        return advogado;
    }

    @Override
    public String toString() {
        return Formatador.data(data) + " | " + advogado.getNome() + " (" + advogado.getRegistro() + ") | "
                + recomendacao;
    }
}
