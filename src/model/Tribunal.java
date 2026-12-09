package model;

import java.io.Serializable;

import util.Validador;

public class Tribunal implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String sigla;
    private final String descricao;
    private final String secao;

    public Tribunal(String sigla, String descricao, String secao) {
        this.sigla = Validador.obrigatorio(sigla, "Sigla").toUpperCase();
        this.descricao = Validador.obrigatorio(descricao, "Descrição");
        this.secao = Validador.obrigatorio(secao, "Seção");
    }

    public String getSigla() {
        return sigla;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSecao() {
        return secao;
    }

    @Override
    public String toString() {
        return sigla + " - " + secao;
    }
}
