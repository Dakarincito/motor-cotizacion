package cl.desafio.infrastructure.rest;

import cl.desafio.domain.Policy;
import cl.desafio.domain.ProductType;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** JSON de salida de las pólizas. */
public record PolicyResponse(
        String policyId,
        String quoteId,
        ProductType product,
        BigDecimal basePremium,
        BigDecimal agreedPremium) {

    public static PolicyResponse from(Policy policy) {
        return new PolicyResponse(
                policy.id(),
                policy.quoteId(),
                policy.product(),
                money(policy.premium().base()),
                money(policy.premium().agreed()));
    }

    private static BigDecimal money(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}