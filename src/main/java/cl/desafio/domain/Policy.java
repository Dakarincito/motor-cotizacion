package cl.desafio.domain;

import java.util.Objects;
import java.util.UUID;

/** Póliza: el contrato emitido a partir de una cotización. */
public record Policy(String id, String quoteId, ProductType product, Premium premium) {

    public Policy {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(quoteId, "quoteId");
        Objects.requireNonNull(product, "product");
        Objects.requireNonNull(premium, "premium");
    }

    public static Policy emitFrom(Quote quote) {
        return new Policy(UUID.randomUUID().toString(), quote.id(), quote.product(), quote.premium());
    }
}