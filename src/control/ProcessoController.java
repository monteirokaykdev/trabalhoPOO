package control;

import dto.ProcessoDTO;
import dto.ProcessoResumoDTO;
import java.util.Arrays;
import java.util.List;

import exception.RegraNegocioException;
import model.EFaseProcesso;
import model.Processo;
import util.Formatador;
import dto.ItemDTO;

public class ProcessoController {
    private final Repositorio repo;

    public ProcessoController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrar(ProcessoDTO dto) {
        Processo processo = new Processo(dto.numero(), Formatador.paraData(dto.dataAbertura()),
                repo.tribunal(dto.tribunal()), repo.pessoa(dto.cliente()), repo.pessoa(dto.parteContraria()));
        if (repo.dados().processos.stream().anyMatch(p -> p.getNumero().equals(processo.getNumero()))) {
            throw new RegraNegocioException("Já existe o processo " + processo.getNumero() + ".");
        }
        repo.dados().processos.add(processo);
        repo.salvar();
    }

    public void alterarFase(String numero, String fase) {
        repo.processo(numero).setFase(EFaseProcesso.valueOf(fase));
        repo.salvar();
    }

    public void alternarConclusao(String numero) {
        Processo processo = repo.processo(numero);
        processo.setConcluido(!processo.isConcluido());
        repo.salvar();
    }

    /** Exclui o processo e, por composição, suas audiências e despesas. */
    public void excluir(String numero) {
        repo.dados().processos.remove(repo.processo(numero));
        repo.salvar();
    }

    public List<ProcessoResumoDTO> listar() {
        return repo.dados().processos.stream().map(p -> new ProcessoResumoDTO(
                p.getNumero(), Formatador.data(p.getDataAbertura()), p.getTribunal().toString(),
                p.getCliente().getNome(), p.getParteContraria().getNome(), p.getFase().name(),
                p.isConcluido() ? "Concluído" : "Em andamento",
                Formatador.moeda(p.getTotalCustas()))).toList();
    }

    public List<ItemDTO> opcoes() {
        return repo.dados().processos.stream().map(p -> new ItemDTO(p.getNumero(), p.toString())).toList();
    }

    public List<ItemDTO> opcoesTribunal() {
        return new TribunalController(repo).opcoes();
    }

    public List<ItemDTO> opcoesPessoa() {
        return repo.pessoas().stream().map(p -> new ItemDTO(p.getCadastroRF(), p.toString())).toList();
    }

    public List<String> fases() {
        return Arrays.stream(EFaseProcesso.values()).map(Enum::name).toList();
    }
}
