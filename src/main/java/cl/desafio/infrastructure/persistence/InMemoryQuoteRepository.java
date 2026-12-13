package cl.desafio.infrastructure.persistence;

import cl.desafio.application.QuoteRepository;
import cl.desafio.domain.Quote;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Adaptador de salida: guarda las cotizaciones en memoria. */
@ApplicationScoped
public class InMemoryQuoteRepository implements QuoteRepository {

    private final Map<String, Quote> quotes = new ConcurrentHashMap<>();

    @Override
    public void save(Quote quote) {
        quotes.put(quote.id(), quote);
    }

    @Override
    public Optional<Quote> findById(String id) {
        return Optional.ofNullable(quotes.get(id));
    }
}