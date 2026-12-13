package cl.desafio.infrastructure.rest;

import cl.desafio.domain.QuoteData;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * JSON de entrada de POST /quotes.
 * El campo "product" indica qué clase de request usar.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "product")
@JsonSubTypes({
        @JsonSubTypes.Type(value = AutoQuoteRequest.class, name = "AUTO"), //si dice AUTO entonces jackson crea un AutoQuoteRequest
        @JsonSubTypes.Type(value = HomeQuoteRequest.class, name = "HOME"), //si dice HOME entonces jackson crea un HomeQuoteRequest
        @JsonSubTypes.Type(value = LifeQuoteRequest.class, name = "LIFE")  //si dice LIFE entonces jackson crea un LifeQuoteRequest

})
public interface QuoteRequest {

    QuoteData toDomain();
}
