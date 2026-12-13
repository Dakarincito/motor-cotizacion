package cl.desafio.domain;

public interface ProductPricer {

    ProductType product();

    Premium calculatePremium(QuoteData data);
}
