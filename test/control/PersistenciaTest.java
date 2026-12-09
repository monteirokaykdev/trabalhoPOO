package control;

import dto.PessoaFisicaDTO;
import dto.PessoaJuridicaDTO;
import dto.TribunalDTO;
import dto.ProcessoDTO;
import dto.AdvogadoDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import exception.RegraNegocioException;

class PersistenciaTest {
    @TempDir
    Path pasta;

    @Test
    void dadosEReferenciasSobrevivemAoArquivo() {
        Path arquivo = pasta.resolve("dados.dat");
        Repositorio repo = new Repositorio(arquivo);
        new PessoaFisicaController(repo).cadastrar(new PessoaFisicaDTO("52998224725", "Ana", "a@b.com", "1"));
        new PessoaJuridicaController(repo).cadastrar(new PessoaJuridicaDTO("11222333000181", "ACME", "c@d.com", "2",
                "529.982.247-25", null));
        new TribunalController(repo).cadastrar(new TribunalDTO("TJRJ", "Tribunal de Justiça", "Petrópolis"));
        new ProcessoController(repo).cadastrar(new ProcessoDTO("001", "10/03/2026", "TJRJ - Petrópolis",
                "529.982.247-25", "11.222.333/0001-81"));

        Repositorio lido = new Repositorio(arquivo);
        assertEquals(1, lido.dados().processos.size());
        assertSame(lido.dados().pessoasFisicas.get(0), lido.dados().processos.get(0).getCliente());
        assertSame(lido.dados().pessoasFisicas.get(0), lido.dados().pessoasJuridicas.get(0).getPreposto());
        assertThrows(RegraNegocioException.class,
                () -> new PessoaFisicaController(lido).excluir("529.982.247-25"));
    }

    @Test
    void cpfDuplicadoEntrePessoaEAdvogadoEhRecusado() {
        Repositorio repo = new Repositorio(pasta.resolve("x.dat"));
        new PessoaFisicaController(repo).cadastrar(new PessoaFisicaDTO("52998224725", "Ana", "a@b.com", "1"));
        assertThrows(RegraNegocioException.class, () -> new AdvogadoController(repo)
                .cadastrar(new AdvogadoDTO("52998224725", "Ana", "a@b.com", "1", "RJ1")));
    }
}
