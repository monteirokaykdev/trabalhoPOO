package model;

import java.io.Serializable;

import util.Validador;

public abstract class Pessoa implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private Email email;
    private String telefone;

    protected Pessoa(String nome, Email email, String telefone) {
        setNome(nome);
        setEmail(email);
        setTelefone(telefone);
    }

    /** Cadastro na Receita Federal (CPF ou CNPJ), conforme a subclasse. */
    public abstract String getCadastroRF();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = Validador.obrigatorio(nome, "Nome");
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(Email email) {
        this.email = Validador.obrigatorio(email, "E-mail");
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = Validador.obrigatorio(telefone, "Telefone");
    }

    @Override
    public String toString() {
        return nome + " (" + getCadastroRF() + ")";
    }
}
