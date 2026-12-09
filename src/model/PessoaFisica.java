package model;

import util.Validador;

public class PessoaFisica extends Pessoa {
    private static final long serialVersionUID = 1L;

    private final Cpf cpf;

    public PessoaFisica(String nome, Email email, String telefone, Cpf cpf) {
        super(nome, email, telefone);
        this.cpf = Validador.obrigatorio(cpf, "CPF");
    }

    public Cpf getCpf() {
        return cpf;
    }

    @Override
    public String getCadastroRF() {
        return cpf.toString();
    }
}
