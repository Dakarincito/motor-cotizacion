package cl.desafio.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public record Premium(BigDecimal base,
                      List<PremiumAdjustment> surcharges,
                      List<PremiumAdjustment> discounts) {

    public Premium {
        Objects.requireNonNull(base, "base");
        surcharges = List.copyOf(surcharges);
        discounts = List.copyOf(discounts);
    }

    public BigDecimal agreed() {
        //formula para la prima convenida
        //base + recargos - descuentos
        return base.add(sum(surcharges)).subtract(sum(discounts));
    }

    //metodo sum donde va a sumar cada lista para recargo y tb cada lista para discounts
    private static BigDecimal sum(List<PremiumAdjustment> adjustments) {
        return adjustments.stream()
                .map(PremiumAdjustment::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}