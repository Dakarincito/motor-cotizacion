package cl.desafio.application;

import cl.desafio.domain.Policy;

import java.util.Optional;

/** Puerto de salida: dónde se guardan las pólizas. */
public interface PolicyRepository {

    void save(Policy policy);

    Optional<Policy> findById(String id);

    boolean existsByQuoteId(String quoteId);

}