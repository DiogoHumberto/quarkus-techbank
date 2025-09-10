package br.com.techbank.coreproposal.infrastructure.rest;

import br.com.techbank.coreproposal.domain.ports.inbound.ProposalOrchestratorService;
import br.com.techbank.coreproposal.infrastructure.rest.dto.EligibilityResponseDto;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.jboss.resteasy.reactive.RestQuery;

import java.util.HashMap;
import java.util.Map;

@Path("/orchestrator")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProposalOrchestratorController {

    @Inject
    ProposalOrchestratorService orchestratorService;


    @GET
    @Path("/eligible")
    public Uni<Response> checkEligibilityGet(@Context UriInfo uriInfo) {
        MultivaluedMap<String, String> queryParams = uriInfo.getQueryParameters();
        Map<String, String> paramMap = new HashMap<>();
        queryParams.forEach((key, values) -> paramMap.put(key, values.getFirst()));

        return orchestratorService.checkEligibility(paramMap)
                .map(options -> Response.ok(EligibilityResponseDto.fromDomain(options)).build())
                .onFailure().recoverWithItem(error ->
                        Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                                .entity(Map.of("error", "Erro ao verificar elegibilidade: " + error.getMessage()))
                                .build());
    }

    @GET
    @Path("v2/eligible")
    public Response testParams(@QueryParam("proposalAmount") Long proposalAmount) {
        return Response.ok(Map.of("uri", proposalAmount)).build();
    }
}