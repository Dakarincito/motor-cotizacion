package cl.desafio.infrastructure.rest;

import cl.desafio.domain.QuoteData;
import cl.desafio.domain.life.LifeQuoteData;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** JSON de entrada para cotizar Vida. */
public record LifeQuoteRequest(
        @NotNull @Min(18) Integer age,
        @NotNull Boolean smoker) implements QuoteRequest {

    @Override
    public QuoteData toDomain() {
        return new LifeQuoteData(age, smoker);
    }
}