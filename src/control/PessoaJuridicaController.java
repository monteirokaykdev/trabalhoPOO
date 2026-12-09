package control;

import dto.PessoaJuridicaDTO;
import java.util.List;

import exception.RegraNegocioException;

import model.Cnpj;
import model.Email;
import model.PessoaJuridica;
import dto.ItemDTO;

public class PessoaJuridicaController {
    private final Repositorio repo;

    public PessoaJuridicaController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrar(PessoaJuridicaDTO dto) {
        PessoaJuridica pessoa = new PessoaJuridica(dto.nome(), new Email(dto.email()), dto.telefone(),
                new Cnpj(dto.cnpj()), repo.pessoaFisica(dto.cpfPreposto()));
        repo.exigirCadastroInedito(pessoa.getCadastroRF());
        repo.dados().pessoasJuridicas.add(pessoa);
        repo.salvar();
    }

    public void alterar(PessoaJuridicaDTO dto) {
        PessoaJuridica pessoa = buscar(dto.cnpj());
        // valida tudo antes de alterar o objeto
        PessoaJuridica novo = new PessoaJuridica(dto.nome(), new Email(dto.email()), dto.telefone(),
                pessoa.getCnpj(), repo.pessoaFisica(dto.cpfPreposto()));
        pessoa.setNome(novo.getNome());
        pessoa.setEmail(novo.getEmail());
        pessoa.setTelefone(novo.getTelefone());
        pessoa.setPreposto(novo.getPreposto());
        repo.salvar();
    }

    public void excluir(String cnpj) {
        PessoaJuridica pessoa = buscar(cnpj);
        repo.exigirSemVinculos(pessoa);
        repo.dados().pessoasJuridicas.remove(pessoa);
        repo.salvar();
    }

    public List<PessoaJuridicaDTO> listar() {
        return repo.dados().pessoasJuridicas.stream().map(p -> new PessoaJuridicaDTO(p.getCadastroRF(),
                p.getNome(), p.getEmail().toString(), p.getTelefone(), p.getPreposto().getCadastroRF(),
                p.getPreposto().toString())).toList();
    }

    public List<ItemDTO> opcoesPreposto() {
        return new PessoaFisicaController(repo).opcoes();
    }

    private PessoaJuridica buscar(String cnpj) {
        return repo.dados().pessoasJuridicas.stream()
                .filter(p -> p.getCadastroRF().equals(cnpj)).findFirst()
                .orElseThrow(() -> new RegraNegocioException("Selecione uma pessoa jurídica."));
    }
}
