package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.RegraNegocioException;
import util.Formatador;

class ProcessoTest {
    private final Email email = new Email("a@b.com");
    private final PessoaFisica cliente = new PessoaFisica("Ana", email, "1", new Cpf("52998224725"));
    private final Advogado advogado = new Advogado("Dr. Bruno", email, "2", new Cpf("11144477735"), "RJ1");
    private final PessoaJuridica empresa = new PessoaJuridica("ACME", email, "3", new Cnpj("11222333000181"),
            cliente);
    private Processo processo;

    @BeforeEach
    void preparar() {
        processo = new Processo("001", Formatador.paraData("10/03/2026"),
                new Tribunal("TJRJ", "Tribunal de Justiça", "Petrópolis"), cliente, empresa);
    }

    @Test
    void honorarioDeAudienciaViraDespesa() {
        processo.adicionarAudiencia(Formatador.paraData("20/04/2026"), advogado, "Acordo", 500);
        processo.adicionarCusta(Formatador.paraData("21/04/2026"), "Xerox", 25.50);

        assertEquals(1, processo.getAudiencias().size());
        assertEquals(2, processo.getCustas().size());
        assertEquals(525.50, processo.getTotalCustas(), 0.001);
    }

    @Test
    void audienciaInvalidaNaoDeixaDespesa() {
        assertThrows(RegraNegocioException.class,
                () -> processo.adicionarAudiencia(Formatador.paraData("20/04/2026"), advogado, "", 500));
        assertTrue(processo.getCustas().isEmpty());
        assertTrue(processo.getAudiencias().isEmpty());
    }

    @Test
    void recusaDataAnteriorAAbertura() {
        assertThrows(RegraNegocioException.class,
                () -> processo.adicionarCusta(Formatador.paraData("01/01/2026"), "Xerox", 10));
    }

    @Test
    void processoConcluidoNaoRecebeLancamentos() {
        processo.setConcluido(true);
        assertThrows(RegraNegocioException.class,
                () -> processo.adicionarCusta(Formatador.paraData("01/05/2026"), "Xerox", 10));
    }

    @Test
    void identificacaoContemPartesETribunal() {
        assertEquals("Processo 001 | Ana x ACME | TJRJ - Petrópolis", processo.toString());
    }

    @Test
    void conversaoDeValoresEDatas() {
        assertEquals(1234.56, Formatador.paraValor("1.234,56"), 0.001);
        assertEquals(1000, Formatador.paraValor("1.000"), 0.001);
        assertThrows(RegraNegocioException.class, () -> Formatador.paraData("31/02/2026"));
    }
}
