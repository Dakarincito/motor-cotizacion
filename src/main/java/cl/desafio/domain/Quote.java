package cl.desafio.domain;

import java.util.Objects;
import java.util.UUID;

public record Quote(String id, QuoteData data, Premium premium) {

    public Quote {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(premium, "premium");
    }

    public static Quote create(QuoteData data, Premium premium) {
        return new Quote(UUID.randomUUID().toString(), data, premium);
    }

    public ProductType product() {
        return data.product();
    }
}
