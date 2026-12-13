package cl.desafio.domain.life;

import cl.desafio.domain.Premium;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LifePricerTest {

    private final LifePricer pricer = new LifePricer();

    @Test
    void fumadorDe40AniosPagaRecargo() {
        Premium premium = pricer.calculatePremium(new LifeQuoteData(40, true));

        assertAmount("200", premium.base());
        assertAmount("100", premium.surcharges().getFirst().amount());
        assertAmount("300", premium.agreed());
    }

    @Test
    void noFumadorDe30AniosNoPagaRecargo() {
        Premium premium = pricer.calculatePremium(new LifeQuoteData(30, false));

        assertAmount("100", premium.base());
        assertTrue(premium.surcharges().isEmpty());
        assertAmount("100", premium.agreed());
    }

    /** Compara montos sin importar la cantidad de decimales (600 = 600.00). */
    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "esperado " + expected + " pero fue " + actual);
    }
}