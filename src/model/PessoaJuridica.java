package model;

import util.Validador;

public class PessoaJuridica extends Pessoa {
    private static final long serialVersionUID = 1L;

    private final Cnpj cnpj;
    private PessoaFisica preposto;

    public PessoaJuridica(String nome, Email email, String telefone, Cnpj cnpj, PessoaFisica preposto) {
        super(nome, email, telefone);
        this.cnpj = Validador.obrigatorio(cnpj, "CNPJ");
        setPreposto(preposto);
    }

    public Cnpj getCnpj() {
        return cnpj;
    }

    public PessoaFisica getPreposto() {
        return preposto;
    }

    public void setPreposto(PessoaFisica preposto) {
        this.preposto = Validador.obrigatorio(preposto, "Preposto");
    }

    @Override
    public String getCadastroRF() {
        return cnpj.toString();
    }
}
