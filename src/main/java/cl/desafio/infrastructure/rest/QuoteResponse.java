package cl.desafio.infrastructure.rest;

import cl.desafio.domain.PremiumAdjustment;
import cl.desafio.domain.ProductType;
import cl.desafio.domain.Quote;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** JSON de salida de POST /quotes: ambas primas con su desglose. */
public record QuoteResponse(
        String quoteId,
        ProductType product,
        BigDecimal basePremium,
        List<PremiumAdjustment> surcharges,
        List<PremiumAdjustment> discounts,
        BigDecimal agreedPremium) {

    public static QuoteResponse from(Quote quote) {
        return new QuoteResponse(
                quote.id(),
                quote.product(),
                money(quote.premium().base()),
                rounded(quote.premium().surcharges()),
                rounded(quote.premium().discounts()),
                money(quote.premium().agreed()));
    }

    //Lo agregamos para redondear hacia arriba, solo por mejor visualizacion
    private static List<PremiumAdjustment> rounded(List<PremiumAdjustment> adjustments) {
        return adjustments.stream()
                .map(a -> new PremiumAdjustment(a.description(), money(a.amount())))
                .toList();
    }
    //Lo agregamos para redondear a 2 decimales, solo por mejor visualizacion
    private static BigDecimal money(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}