package cl.desafio.domain.life;

import cl.desafio.domain.ProductType;
import cl.desafio.domain.QuoteData;

/** Datos para cotizar Vida: edad del asegurado y si es fumador. */
public record LifeQuoteData(int age, boolean smoker) implements QuoteData {

    private static final int MAX_ISSUE_AGE = 70;

    @Override
    public ProductType product() {
        return ProductType.LIFE;
    }

    /** Vida se rechaza si el asegurado supera los 70 años. */
    @Override
    public boolean canBeIssued() {
        return age <= MAX_ISSUE_AGE;
    }
}