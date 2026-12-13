package cl.desafio.domain.home;

import cl.desafio.domain.Premium;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HomePricerTest {

    private final HomePricer pricer = new HomePricer();

    @Test
    void primaEs015PorCientoDelValorAsegurado() {
        Premium premium = pricer.calculatePremium(new HomeQuoteData(new BigDecimal("100000")));

        assertAmount("150", premium.base());
        assertAmount("150", premium.agreed());
    }

    @Test
    void noTieneRecargos() {
        Premium premium = pricer.calculatePremium(new HomeQuoteData(new BigDecimal("40000")));

        assertTrue(premium.surcharges().isEmpty());
        assertAmount("60", premium.agreed());
    }

    /** Compara montos sin importar la cantidad de decimales (600 = 600.00). */
    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "esperado " + expected + " pero fue " + actual);
    }
}