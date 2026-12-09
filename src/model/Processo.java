package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import exception.RegraNegocioException;
import util.Formatador;
import util.Validador;

public class Processo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String numero;
    private final Date dataAbertura;
    private final Tribunal tribunal;
    private final Pessoa cliente;
    private final Pessoa parteContraria;
    private EFaseProcesso fase = EFaseProcesso.INICIAL;
    private boolean concluido;
    private final List<Audiencia> audiencias = new ArrayList<>();
    private final List<Despesa> custas = new ArrayList<>();

    public Processo(String numero, Date dataAbertura, Tribunal tribunal, Pessoa cliente, Pessoa parteContraria) {
        this.numero = Validador.obrigatorio(numero, "Número");
        this.dataAbertura = new Date(Validador.obrigatorio(dataAbertura, "Data de abertura").getTime());
        this.tribunal = Validador.obrigatorio(tribunal, "Tribunal");
        this.cliente = Validador.obrigatorio(cliente, "Cliente");
        this.parteContraria = Validador.obrigatorio(parteContraria, "Parte contrária");
        if (cliente.getCadastroRF().equals(parteContraria.getCadastroRF())) {
            throw new RegraNegocioException("Cliente e parte contrária não podem ser a mesma pessoa.");
        }
    }

    /**
     * Registra a audiência e, se houver honorário, lança a despesa correspondente.
     * Tudo é validado antes de alterar o processo.
     */
    public void adicionarAudiencia(Date data, Advogado advogado, String recomendacao, double honorario) {
        validarLancamento(data);
        if (!(honorario >= 0)) {
            throw new RegraNegocioException("O honorário não pode ser negativo.");
        }
        Audiencia audiencia = new Audiencia(data, advogado, recomendacao);
        if (honorario > 0) {
            custas.add(criarHonorario(data, advogado, honorario));
        }
        audiencias.add(audiencia);
    }

    /** Honorário por atuação fora de audiência. */
    public void lancarHonorario(Date data, Advogado advogado, double valor) {
        validarLancamento(data);
        Validador.obrigatorio(advogado, "Advogado");
        custas.add(criarHonorario(data, advogado, valor));
    }

    public void adicionarCusta(Date data, String descricao, double valor) {
        validarLancamento(data);
        custas.add(new Despesa(data, descricao, valor));
    }

    private Despesa criarHonorario(Date data, Advogado advogado, double valor) {
        return new Despesa(data, "Honorários - " + advogado.getNome() + " (" + advogado.getRegistro() + ")", valor);
    }

    private void validarLancamento(Date data) {
        if (concluido) {
            throw new RegraNegocioException("Processo concluído: reabra-o para fazer novos lançamentos.");
        }
        if (Validador.obrigatorio(data, "Data").before(dataAbertura)) {
            throw new RegraNegocioException("A data não pode ser anterior à abertura do processo ("
                    + Formatador.data(dataAbertura) + ").");
        }
    }

    public List<String> getAudiencias() {
        return audiencias.stream().map(Audiencia::toString).toList();
    }

    public List<String> getCustas() {
        return custas.stream().map(Despesa::toString).toList();
    }

    public double getTotalCustas() {
        return custas.stream().mapToDouble(Despesa::getValor).sum();
    }

    public boolean envolve(Pessoa pessoa) {
        return cliente == pessoa || parteContraria == pessoa;
    }

    public boolean temAudienciaCom(Advogado advogado) {
        return audiencias.stream().anyMatch(a -> a.getAdvogado() == advogado);
    }

    public String getNumero() {
        return numero;
    }

    public Date getDataAbertura() {
        return new Date(dataAbertura.getTime());
    }

    public Tribunal getTribunal() {
        return tribunal;
    }

    public Pessoa getCliente() {
        return cliente;
    }

    public Pessoa getParteContraria() {
        return parteContraria;
    }

    public EFaseProcesso getFase() {
        return fase;
    }

    public void setFase(EFaseProcesso fase) {
        if (concluido) {
            throw new RegraNegocioException("Processo concluído: reabra-o para mudar a fase.");
        }
        this.fase = Validador.obrigatorio(fase, "Fase");
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }

    /** Identificação do processo, das partes e do tribunal. */
    @Override
    public String toString() {
        return "Processo " + numero + " | " + cliente.getNome() + " x " + parteContraria.getNome() + " | "
                + tribunal;
    }
}
