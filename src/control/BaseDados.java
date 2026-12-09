package control;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import model.Advogado;
import model.PessoaFisica;
import model.PessoaJuridica;
import model.Processo;
import model.Tribunal;

/**
 * Raiz do grafo de objetos. Um único arquivo preserva as referências entre eles.
 * Audiências e despesas ficam dentro de cada Processo (composição).
 */
class BaseDados implements Serializable {
    private static final long serialVersionUID = 1L;

    final List<PessoaFisica> pessoasFisicas = new ArrayList<>();
    final List<PessoaJuridica> pessoasJuridicas = new ArrayList<>();
    final List<Advogado> advogados = new ArrayList<>();
    final List<Tribunal> tribunais = new ArrayList<>();
    final List<Processo> processos = new ArrayList<>();
}
