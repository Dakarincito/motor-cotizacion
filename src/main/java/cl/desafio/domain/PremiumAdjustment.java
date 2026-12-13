package cl.desafio.domain;

import java.math.BigDecimal;
import java.util.Objects;


public record PremiumAdjustment(String description, BigDecimal amount) {

    public PremiumAdjustment {
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(amount, "amount");
    }
}
