package control;

import dto.AdvogadoDTO;
import java.util.List;

import exception.RegraNegocioException;
import model.Advogado;
import model.Cpf;
import model.Email;
import dto.ItemDTO;

public class AdvogadoController {
    private final Repositorio repo;

    public AdvogadoController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrar(AdvogadoDTO dto) {
        Advogado advogado = new Advogado(dto.nome(), new Email(dto.email()), dto.telefone(), new Cpf(dto.cpf()),
                dto.registro());
        repo.exigirCadastroInedito(advogado.getCadastroRF());
        if (repo.dados().advogados.stream().anyMatch(a -> a.getRegistro().equals(advogado.getRegistro()))) {
            throw new RegraNegocioException("Já existe um advogado com o registro " + advogado.getRegistro() + ".");
        }
        repo.dados().advogados.add(advogado);
        repo.salvar();
    }

    public void alterar(AdvogadoDTO dto) {
        Advogado advogado = repo.advogado(dto.cpf());
        // valida tudo antes de alterar o objeto
        Advogado novo = new Advogado(dto.nome(), new Email(dto.email()), dto.telefone(), advogado.getCpf(),
                advogado.getRegistro());
        advogado.setNome(novo.getNome());
        advogado.setEmail(novo.getEmail());
        advogado.setTelefone(novo.getTelefone());
        repo.salvar();
    }

    public void excluir(String cpf) {
        Advogado advogado = repo.advogado(cpf);
        repo.exigirSemVinculos(advogado);
        if (repo.dados().processos.stream().anyMatch(p -> p.temAudienciaCom(advogado))) {
            throw new RegraNegocioException(advogado.getNome() + " possui audiências registradas.");
        }
        repo.dados().advogados.remove(advogado);
        repo.salvar();
    }

    public List<AdvogadoDTO> listar() {
        return repo.dados().advogados.stream().map(a -> new AdvogadoDTO(a.getCadastroRF(), a.getNome(),
                a.getEmail().toString(), a.getTelefone(), a.getRegistro())).toList();
    }

    public List<ItemDTO> opcoes() {
        return repo.dados().advogados.stream()
                .map(a -> new ItemDTO(a.getCadastroRF(), a.getNome() + " (" + a.getRegistro() + ")")).toList();
    }
}
