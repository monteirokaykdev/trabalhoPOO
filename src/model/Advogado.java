package model;

import util.Validador;

public class Advogado extends PessoaFisica {
    private static final long serialVersionUID = 1L;

    private final String registro;

    public Advogado(String nome, Email email, String telefone, Cpf cpf, String registro) {
        super(nome, email, telefone, cpf);
        this.registro = Validador.obrigatorio(registro, "Registro (OAB)").toUpperCase();
    }

    public String getRegistro() {
        return registro;
    }
}
