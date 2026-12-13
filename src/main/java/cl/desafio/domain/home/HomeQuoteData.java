package cl.desafio.domain.home;

import cl.desafio.domain.ProductType;
import cl.desafio.domain.QuoteData;

import java.math.BigDecimal;

public record HomeQuoteData(BigDecimal insuredValue) implements QuoteData {

    @Override
    public ProductType product() {
        return ProductType.HOME;
    }
}