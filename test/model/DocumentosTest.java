package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import exception.RegraNegocioException;

class DocumentosTest {
    @Test
    void cpfValidoEhFormatado() {
        assertEquals("529.982.247-25", new Cpf("52998224725").toString());
    }

    @Test
    void cpfInvalidoEhRejeitado() {
        assertThrows(RegraNegocioException.class, () -> new Cpf("529.982.247-24"));
        assertThrows(RegraNegocioException.class, () -> new Cpf("111.111.111-11"));
    }

    @Test
    void cnpjNumericoEAlfanumerico() {
        assertEquals("11.222.333/0001-81", new Cnpj("11222333000181").toString());
        assertEquals("12.ABC.345/01DE-35", new Cnpj("12abc34501de35").toString());
        assertThrows(RegraNegocioException.class, () -> new Cnpj("11.222.333/0001-80"));
    }

    @Test
    void emailInvalidoEhRejeitado() {
        assertThrows(RegraNegocioException.class, () -> new Email("sem-arroba"));
    }
}
