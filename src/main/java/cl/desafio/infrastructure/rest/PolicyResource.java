package cl.desafio.infrastructure.rest;

import cl.desafio.application.PolicyRejectedException;
import cl.desafio.application.PolicyService;
import cl.desafio.application.ResourceNotFoundException;
import cl.desafio.domain.Policy;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.util.Map;

/** Adaptador de entrada: endpoints POST /policies y GET /policies/{id}. */
@Path("/policies")
public class PolicyResource {

    private final PolicyService policyService;

    public PolicyResource(PolicyService policyService) {
        this.policyService = policyService;
    }

    @POST
    public Response emit(@NotNull @Valid EmitPolicyRequest request) {
        Policy policy = policyService.emit(request.quoteId());
        return Response.status(Response.Status.CREATED)
                .entity(PolicyResponse.from(policy))
                .build();
    }

    @GET
    @Path("/{id}")
    public PolicyResponse findById(@PathParam("id") String id) {
        return PolicyResponse.from(policyService.findById(id));
    }

    //por si no existe la cotizacion
    @ServerExceptionMapper
    public Response notFound(ResourceNotFoundException e) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity(Map.of("message", e.getMessage()))
                .build();
    }

    //existe la cotizacion pero rechazo emitir por ser +70 años
    @ServerExceptionMapper
    public Response rejected(PolicyRejectedException e) {
        return Response.status(422)
                .entity(Map.of("message", e.getMessage()))
                .build();
    }
}
