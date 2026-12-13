package cl.desafio.application;

import cl.desafio.domain.Premium;
import cl.desafio.domain.ProductPricer;
import cl.desafio.domain.ProductType;
import cl.desafio.domain.Quote;
import cl.desafio.domain.QuoteData;
import io.quarkus.arc.All;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@ApplicationScoped
public class QuoteService {

    private final Map<ProductType, ProductPricer> pricers;
    private final QuoteRepository repository;

    public QuoteService(@All List<ProductPricer> pricers, QuoteRepository repository) {
        this.pricers = pricers.stream()
                .collect(Collectors.toMap(ProductPricer::product, Function.identity()));
        this.repository = repository;
    }

    public Quote quote(QuoteData data) {
        ProductType product = data.product(); //obtengo el valor de producto osea "AUTO"
        ProductPricer pricer = pricerFor(product); // buscamos su pricer, en este caso AUTOPRICER, esto ya que cada propducto tiene sus reglas 3 % del vehículo, +20 % si el conductor es joven.
        Premium premium = pricer.calculatePremium(data); // calculamos su prima (con la formula general)
        Quote quote = Quote.create(data, premium); //creo la cotizacion
        repository.save(quote); //guardo la cotizacion en memoria
        return quote;
    }

    private ProductPricer pricerFor(ProductType product) {
        ProductPricer pricer = pricers.get(product);
        if (pricer == null) {
            throw new IllegalArgumentException("Producto no soportado: " + product);
        }
        return pricer;
    }
}