package cl.desafio.domain.life;

import cl.desafio.domain.Premium;
import cl.desafio.domain.PremiumAdjustment;
import cl.desafio.domain.ProductPricer;
import cl.desafio.domain.ProductType;
import cl.desafio.domain.QuoteData;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Vida: prima base = monto fijo según tramo de edad.
 *   18 a 30 años: 100
 *   31 a 50 años: 200
 *   51 o más:     400
 * Recargo de 50 % sobre la prima base si es fumador.
 */
@ApplicationScoped
public class LifePricer implements ProductPricer {

    private static final BigDecimal SMOKER_RATE = new BigDecimal("0.50");

    @Override
    public ProductType product() {
        return ProductType.LIFE;
    }

    @Override
    public Premium calculatePremium(QuoteData data) {
        LifeQuoteData life = (LifeQuoteData) data;
        BigDecimal base = basePremiumByAge(life.age());

        List<PremiumAdjustment> surcharges = new ArrayList<>();
        if (life.smoker()) {
            surcharges.add(new PremiumAdjustment(
                    "Recargo fumador",
                    base.multiply(SMOKER_RATE)));
        }

        return new Premium(base, surcharges, List.of());
    }

    //calculo su valor de prima base segun su edad
    private static BigDecimal basePremiumByAge(int age) {
        if (age <= 30) {
            return new BigDecimal("100");
        }
        if (age <= 50) {
            return new BigDecimal("200");
        }
        return new BigDecimal("400");
    }
}