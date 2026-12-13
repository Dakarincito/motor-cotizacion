package cl.desafio.domain.auto;

import cl.desafio.domain.ProductType;
import cl.desafio.domain.QuoteData;

import java.math.BigDecimal;

public record AutoQuoteData(BigDecimal vehicleValue, int driverAge) implements QuoteData {

    @Override
    public ProductType product() {
        return ProductType.AUTO;
    }
}