package cl.desafio.domain.home;

import cl.desafio.domain.Premium;
import cl.desafio.domain.ProductPricer;
import cl.desafio.domain.ProductType;
import cl.desafio.domain.QuoteData;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

/**
 * Hogar: prima base = 0,15 % del valor asegurado.
 * Sin recargos ni descuentos.
 */
@ApplicationScoped
public class HomePricer implements ProductPricer {

    private static final BigDecimal BASE_RATE = new BigDecimal("0.0015");

    @Override
    public ProductType product() {
        return ProductType.HOME;
    }

    @Override
    public Premium calculatePremium(QuoteData data) {
        HomeQuoteData home = (HomeQuoteData) data;
        BigDecimal base = home.insuredValue().multiply(BASE_RATE);

        return new Premium(base, List.of(), List.of());
    }
}