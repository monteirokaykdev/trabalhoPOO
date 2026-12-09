package control;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import exception.RegraNegocioException;
import model.Advogado;
import model.Pessoa;
import model.PessoaFisica;
import model.Processo;
import model.Tribunal;
import persistence.ArquivoBinario;

/** Estado compartilhado pelos controllers e ponto único de gravação. */
public class Repositorio {
    private final ArquivoBinario<BaseDados> arquivo;
    private final BaseDados dados;

    public Repositorio(Path caminho) {
        arquivo = new ArquivoBinario<>(caminho);
        dados = arquivo.existe() ? arquivo.carregar() : new BaseDados();
    }

    BaseDados dados() {
        return dados;
    }

    void salvar() {
        arquivo.salvar(dados);
    }

    /** Advogados são pessoas físicas e também podem ser parte ou preposto. */
    List<PessoaFisica> fisicas() {
        List<PessoaFisica> todas = new ArrayList<>(dados.pessoasFisicas);
        todas.addAll(dados.advogados);
        return todas;
    }

    List<Pessoa> pessoas() {
        List<Pessoa> todas = new ArrayList<>(fisicas());
        todas.addAll(dados.pessoasJuridicas);
        return todas;
    }

    Pessoa pessoa(String cadastroRF) {
        return pessoas().stream().filter(p -> p.getCadastroRF().equals(cadastroRF)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione uma pessoa."));
    }

    PessoaFisica pessoaFisica(String cpf) {
        return fisicas().stream().filter(p -> p.getCadastroRF().equals(cpf)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione uma pessoa física."));
    }

    Advogado advogado(String cpf) {
        return dados.advogados.stream().filter(a -> a.getCadastroRF().equals(cpf)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione um advogado."));
    }

    Tribunal tribunal(String chave) {
        return dados.tribunais.stream().filter(t -> t.toString().equals(chave)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione um tribunal."));
    }

    Processo processo(String numero) {
        return dados.processos.stream().filter(p -> p.getNumero().equals(numero)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione um processo."));
    }

    /** Impede excluir quem ainda é referenciado, para não deixar objetos órfãos. */
    void exigirSemVinculos(Pessoa pessoa) {
        if (dados.processos.stream().anyMatch(p -> p.envolve(pessoa))) {
            throw new RegraNegocioException(pessoa.getNome() + " é parte em um processo.");
        }
        if (dados.pessoasJuridicas.stream().anyMatch(j -> j.getPreposto() == pessoa)) {
            throw new RegraNegocioException(pessoa.getNome() + " é preposto de uma pessoa jurídica.");
        }
    }

    void exigirCadastroInedito(String cadastroRF) {
        if (pessoas().stream().anyMatch(p -> p.getCadastroRF().equals(cadastroRF))) {
            throw new RegraNegocioException("Já existe uma pessoa com o cadastro " + cadastroRF + ".");
        }
    }
}
