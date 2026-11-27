import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorExpressaoTest {

    @Test
    void deveCalcularExpressaoConjuncaoVerdadeira() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("V E V");
        assertEquals(true, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoConjuncaoFalsa() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("V E F");
        assertEquals(false, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoDisjuncaoVerdadeira() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("F OU V");
        assertEquals(true, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoDisjuncaoFalsa() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("F OU F");
        assertEquals(false, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoNegacao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("NAO V");
        assertEquals(false, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoCombinada() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("V E V E F OU V");
        assertEquals(true, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoCombinadaComNegacao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("NAO F E V");
        assertEquals(true, interpretador.interpretar());
    }

    @Test
    void deveRetonarExcecaoElementoInvalido() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("V XOU F");
            assertEquals(true, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetonarExcecaoInvalida() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas("V E");
            assertEquals(true, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }

}
