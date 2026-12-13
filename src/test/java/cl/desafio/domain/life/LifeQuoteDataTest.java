package cl.desafio.domain.life;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LifeQuoteDataTest {

    @Test
    void seEmiteHasta70AniosYSeRechazaDesde71() {
        assertTrue(new LifeQuoteData(70, false).canBeIssued());
        assertFalse(new LifeQuoteData(71, false).canBeIssued());
    }
}