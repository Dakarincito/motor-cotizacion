package cl.desafio.application;

import cl.desafio.domain.Quote;

import java.util.Optional;

/** Puerto de salida: dónde se guardan las cotizaciones. */
public interface QuoteRepository {

    void save(Quote quote);

    Optional<Quote> findById(String id);
}
