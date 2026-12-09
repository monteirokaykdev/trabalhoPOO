package control;

import dto.AudienciaDTO;
import java.util.List;

import util.Formatador;
import dto.ItemDTO;

public class AudienciaController {
    private final Repositorio repo;

    public AudienciaController(Repositorio repo) {
        this.repo = repo;
    }

    /** Honorário em branco significa que não há lançamento. */
    public void cadastrar(AudienciaDTO dto) {
        double valor = dto.honorario() == null || dto.honorario().isBlank() ? 0
                : Formatador.paraValor(dto.honorario());
        repo.processo(dto.numeroProcesso()).adicionarAudiencia(Formatador.paraData(dto.data()),
                repo.advogado(dto.cpfAdvogado()), dto.recomendacao(), valor);
        repo.salvar();
    }

    public List<String> listar(String numeroProcesso) {
        return repo.processo(numeroProcesso).getAudiencias();
    }

    public List<ItemDTO> opcoesProcesso() {
        return new ProcessoController(repo).opcoes();
    }

    public List<ItemDTO> opcoesAdvogado() {
        return new AdvogadoController(repo).opcoes();
    }
}
