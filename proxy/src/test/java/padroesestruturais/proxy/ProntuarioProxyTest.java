package padroesestruturais.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProntuarioProxyTest {

    @BeforeEach
    void setUp() {
        BancoProntuarios.addProntuario(new Prontuario(1, "João", "Juiz de Fora", "Hipertensão", "Losartana"));
        BancoProntuarios.addProntuario(new Prontuario(2, "Maria", "Juiz de Fora", "Diabetes", "Metformina"));
    }

    @Test
    void deveRetornarDadosPessoaisPaciente() {
        ProntuarioProxy prontuario = new ProntuarioProxy(1);

        assertEquals(Arrays.asList("João", "Juiz de Fora"), prontuario.obterDadosPessoais());
    }

    @Test
    void deveRetornarHistoricoClinicoPaciente() {
        Profissional profissional = new Profissional("Ana", true);
        ProntuarioProxy prontuario = new ProntuarioProxy(2);

        assertEquals(Arrays.asList("Diabetes", "Metformina"), prontuario.obterHistoricoClinico(profissional));
    }

    @Test
    void deveRetornarExcecaoProfissionalNaoAutorizadoConsultarHistorico() {
        try {
            Profissional profissional = new Profissional("Joana", false);
            ProntuarioProxy prontuario = new ProntuarioProxy(2);

            prontuario.obterHistoricoClinico(profissional);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Profissional não autorizado", e.getMessage());
        }
    }
}
