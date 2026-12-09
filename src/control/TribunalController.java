package control;

import dto.TribunalDTO;
import java.util.List;

import exception.RegraNegocioException;
import model.Tribunal;
import dto.ItemDTO;

public class TribunalController {
    private final Repositorio repo;

    public TribunalController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrar(TribunalDTO dto) {
        Tribunal tribunal = new Tribunal(dto.sigla(), dto.descricao(), dto.secao());
        if (repo.dados().tribunais.stream().anyMatch(t -> t.toString().equalsIgnoreCase(tribunal.toString()))) {
            throw new RegraNegocioException("Tribunal já cadastrado: " + tribunal);
        }
        repo.dados().tribunais.add(tribunal);
        repo.salvar();
    }

    public void excluir(String chave) {
        Tribunal tribunal = repo.tribunal(chave);
        if (repo.dados().processos.stream().anyMatch(p -> p.getTribunal() == tribunal)) {
            throw new RegraNegocioException("Há processos tramitando em " + tribunal + ".");
        }
        repo.dados().tribunais.remove(tribunal);
        repo.salvar();
    }

    public List<TribunalDTO> listar() {
        return repo.dados().tribunais.stream()
                .map(t -> new TribunalDTO(t.getSigla(), t.getDescricao(), t.getSecao())).toList();
    }

    public List<ItemDTO> opcoes() {
        return repo.dados().tribunais.stream().map(t -> new ItemDTO(t.toString(), t.toString())).toList();
    }
}
