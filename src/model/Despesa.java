package model;

import java.io.Serializable;
import java.util.Date;

import exception.RegraNegocioException;
import util.Formatador;
import util.Validador;

/** Parte de um Processo (composição): só o Processo a instancia. */
public class Despesa implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Date data;
    private final String descricao;
    private final double valor;

    Despesa(Date data, String descricao, double valor) {
        if (!(valor > 0) || Double.isInfinite(valor)) {
            throw new RegraNegocioException("O valor da despesa deve ser maior que zero.");
        }
        this.data = new Date(Validador.obrigatorio(data, "Data").getTime());
        this.descricao = Validador.obrigatorio(descricao, "Descrição");
        this.valor = valor;
    }

    public Date getData() {
        return new Date(data.getTime());
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return Formatador.data(data) + " | " + descricao + " | " + Formatador.moeda(valor);
    }
}
