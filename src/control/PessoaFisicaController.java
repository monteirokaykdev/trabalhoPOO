package control;

import dto.PessoaFisicaDTO;
import java.util.List;

import model.Cpf;
import model.Email;
import model.PessoaFisica;
import dto.ItemDTO;

public class PessoaFisicaController {
    private final Repositorio repo;

    public PessoaFisicaController(Repositorio repo) {
        this.repo = repo;
    }

    public void cadastrar(PessoaFisicaDTO dto) {
        PessoaFisica pessoa = new PessoaFisica(dto.nome(), new Email(dto.email()), dto.telefone(),
                new Cpf(dto.cpf()));
        repo.exigirCadastroInedito(pessoa.getCadastroRF());
        repo.dados().pessoasFisicas.add(pessoa);
        repo.salvar();
    }

    public void alterar(PessoaFisicaDTO dto) {
        PessoaFisica pessoa = repo.pessoaFisica(dto.cpf());
        // valida tudo antes de alterar o objeto
        PessoaFisica novo = new PessoaFisica(dto.nome(), new Email(dto.email()), dto.telefone(), pessoa.getCpf());
        pessoa.setNome(novo.getNome());
        pessoa.setEmail(novo.getEmail());
        pessoa.setTelefone(novo.getTelefone());
        repo.salvar();
    }

    public void excluir(String cpf) {
        PessoaFisica pessoa = repo.pessoaFisica(cpf);
        repo.exigirSemVinculos(pessoa);
        repo.dados().pessoasFisicas.remove(pessoa);
        repo.salvar();
    }

    public List<PessoaFisicaDTO> listar() {
        return repo.dados().pessoasFisicas.stream().map(p -> new PessoaFisicaDTO(
                p.getCadastroRF(), p.getNome(), p.getEmail().toString(), p.getTelefone())).toList();
    }

    /** Todas as pessoas físicas (inclusive advogados), para escolha de preposto. */
    public List<ItemDTO> opcoes() {
        return repo.fisicas().stream().map(p -> new ItemDTO(p.getCadastroRF(), p.toString())).toList();
    }
}
