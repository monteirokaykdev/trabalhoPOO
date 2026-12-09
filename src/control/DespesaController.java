package control;

import dto.CustaDTO;
import dto.HonorarioDTO;
import java.util.List;

import util.Formatador;
import dto.ItemDTO;

public class DespesaController {
    private final Repositorio repo;

    public DespesaController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrarCusta(CustaDTO dto) {
        repo.processo(dto.numeroProcesso()).adicionarCusta(Formatador.paraData(dto.data()), dto.descricao(),
                Formatador.paraValor(dto.valor()));
        repo.salvar();
    }

    public void cadastrarHonorario(HonorarioDTO dto) {
        repo.processo(dto.numeroProcesso()).lancarHonorario(Formatador.paraData(dto.data()),
                repo.advogado(dto.cpfAdvogado()), Formatador.paraValor(dto.valor()));
        repo.salvar();
    }

    public List<String> listar(String numeroProcesso) {
        return repo.processo(numeroProcesso).getCustas();
    }

    public String total(String numeroProcesso) {
        return Formatador.moeda(repo.processo(numeroProcesso).getTotalCustas());
    }

    public List<ItemDTO> opcoesProcesso() {
        return new ProcessoController(repo).opcoes();
    }

    public List<ItemDTO> opcoesAdvogado() {
        return new AdvogadoController(repo).opcoes();
    }
}
