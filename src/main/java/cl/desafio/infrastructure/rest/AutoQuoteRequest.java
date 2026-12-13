package cl.desafio.infrastructure.rest;

import cl.desafio.domain.QuoteData;
import cl.desafio.domain.auto.AutoQuoteData;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

/** JSON de entrada para cotizar Auto. */
public record AutoQuoteRequest(
        @NotNull @Positive BigDecimal vehicleValue,
        @NotNull @PositiveOrZero Integer driverAge) implements QuoteRequest {

    @Override
    public QuoteData toDomain() {
        return new AutoQuoteData(vehicleValue, driverAge);
    }
}