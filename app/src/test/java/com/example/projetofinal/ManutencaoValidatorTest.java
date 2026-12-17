package com.example.projetofinal;

import static org.junit.Assert.assertEquals;

import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.model.ValidacaoException;
import com.example.projetofinal.validation.ManutencaoValidator;

import org.junit.Test;

public class ManutencaoValidatorTest {
    private final ManutencaoValidator validator = new ManutencaoValidator();

    // RF01
    @Test
    public void deveAceitarManutencaoValida() throws ValidacaoException {
        Manutencao m = validator.criar(" Óleo ", "Motor", "150,50", "1000", "10/12/2026");
        assertEquals("Óleo", m.getServico());
        assertEquals(150.5, m.getValor(), 0.001);
    }

    // RF02
    @Test(expected = ValidacaoException.class)
    public void deveRecusarServicoVazio() throws ValidacaoException {
        validator.criar(" ", "Motor", "100", "10", "10/12/2026");
    }

    // RF02
    @Test(expected = ValidacaoException.class)
    public void deveRecusarValorZero() throws ValidacaoException {
        validator.criar("Óleo", "Motor", "0", "10", "10/12/2026");
    }

    // RF02
    @Test(expected = ValidacaoException.class)
    public void deveRecusarKmNegativa() throws ValidacaoException {
        validator.criar("Óleo", "Motor", "100", "-1", "10/12/2026");
    }

    // RF02
    @Test(expected = ValidacaoException.class)
    public void deveRecusarDataInexistente() throws ValidacaoException {
        validator.criar("Óleo", "Motor", "100", "10", "31/02/2026");
    }
}
