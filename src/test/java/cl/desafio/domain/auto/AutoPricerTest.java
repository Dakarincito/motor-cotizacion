package cl.desafio.domain.auto;

import cl.desafio.domain.Premium;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AutoPricerTest {

    private final AutoPricer pricer = new AutoPricer();

    @Test
    void conductorDe22AniosPagaRecargo() {
        // Ejemplo del PDF: vehículo de 20.000, conductor de 22 años
        Premium premium = pricer.calculatePremium(new AutoQuoteData(new BigDecimal("20000"), 22));

        assertAmount("600", premium.base());
        assertAmount("120", premium.surcharges().getFirst().amount());
        assertAmount("720", premium.agreed());
    }

    @Test
    void conductorDe24AniosPagaRecargo() {
        Premium premium = pricer.calculatePremium(new AutoQuoteData(new BigDecimal("20000"), 24));

        assertAmount("720", premium.agreed());
    }

    @Test
    void conductorDe25AniosNoPagaRecargo() {
        Premium premium = pricer.calculatePremium(new AutoQuoteData(new BigDecimal("20000"), 25));

        assertAmount("600", premium.base());
        assertTrue(premium.surcharges().isEmpty());
        assertAmount("600", premium.agreed());
    }

    /** Compara montos sin importar la cantidad de decimales (600 = 600.00). */
    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "esperado " + expected + " pero fue " + actual);
    }
}