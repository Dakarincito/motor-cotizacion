package cl.desafio.domain.auto;

import cl.desafio.domain.*;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class AutoPricer implements ProductPricer {

    private static final BigDecimal BASE_RATE = new BigDecimal("0.03");
    private static final BigDecimal YOUNG_DRIVER_RATE = new BigDecimal("0.20");
    private static final int YOUNG_DRIVER_AGE_LIMIT = 25;

    @Override
    public ProductType product() {
        return ProductType.AUTO;
    }

    @Override
    public Premium calculatePremium(QuoteData data) {
        AutoQuoteData auto = (AutoQuoteData) data;
        BigDecimal base = auto.vehicleValue().multiply(BASE_RATE);

        List<PremiumAdjustment> surcharges = new ArrayList<>();
        if (auto.driverAge() < YOUNG_DRIVER_AGE_LIMIT) {
            surcharges.add(new PremiumAdjustment(
                    "Recargo conductor menor de 25 años",
                    base.multiply(YOUNG_DRIVER_RATE)));
        }

        return new Premium(base, surcharges, List.of());
    }
}
