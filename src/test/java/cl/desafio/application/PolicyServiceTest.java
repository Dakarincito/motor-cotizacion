package cl.desafio.application;

import cl.desafio.domain.Policy;
import cl.desafio.domain.Premium;
import cl.desafio.domain.Quote;
import cl.desafio.domain.home.HomeQuoteData;
import cl.desafio.infrastructure.persistence.InMemoryPolicyRepository;
import cl.desafio.infrastructure.persistence.InMemoryQuoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PolicyServiceTest {

    private QuoteRepository quoteRepository;
    private PolicyService service;

    @BeforeEach
    void setUp() {
        quoteRepository = new InMemoryQuoteRepository();
        service = new PolicyService(quoteRepository, new InMemoryPolicyRepository());
    }

    //agrego este test como opcional para testear que se emite y se pueda consultar
    //no lo pide el desafio pero voluntariamente es por buenas practicas
    @Test
    void emiteYConsultaUnaPoliza() {
        Quote quote = savedQuote();

        Policy emitted = service.emit(quote.id());
        Policy found = service.findById(emitted.id());

        assertEquals(quote.id(), found.quoteId());
    }

    private Quote savedQuote() {
        Premium premium = new Premium(new BigDecimal("150"), List.of(), List.of());
        Quote quote = Quote.create(new HomeQuoteData(new BigDecimal("100000")), premium);
        quoteRepository.save(quote);
        return quote;
    }
}