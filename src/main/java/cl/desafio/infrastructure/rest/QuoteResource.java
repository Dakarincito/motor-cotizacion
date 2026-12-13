package cl.desafio.infrastructure.rest;

import cl.desafio.application.QuoteService;
import cl.desafio.domain.Quote;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

/** Adaptador de entrada: endpoint POST /quotes. */
@Path("/quotes")
public class QuoteResource {

    private final QuoteService quoteService;

    public QuoteResource(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @POST
    public Response create(@NotNull @Valid QuoteRequest request) {
        Quote quote = quoteService.quote(request.toDomain());
        return Response.status(Response.Status.CREATED)
                .entity(QuoteResponse.from(quote)) //aca tomamos el objeto de quote y lo modelamos a json para mostrarselo a cliente
                .build();
    }
}