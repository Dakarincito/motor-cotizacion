package cl.desafio.infrastructure.rest;

import cl.desafio.domain.QuoteData;
import cl.desafio.domain.home.HomeQuoteData;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/** JSON de entrada para cotizar Hogar. */
public record HomeQuoteRequest(
        @NotNull @Positive BigDecimal insuredValue) implements QuoteRequest {

    @Override
    public QuoteData toDomain() {
        return new HomeQuoteData(insuredValue);
    }
}