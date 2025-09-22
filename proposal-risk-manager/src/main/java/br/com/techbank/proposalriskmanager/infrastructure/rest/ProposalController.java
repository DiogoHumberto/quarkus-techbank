package br.com.techbank.proposalriskmanager.infrastructure.rest;

import br.com.techbank.proposalriskmanager.domain.ports.inbound.ProposalService;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ProposalRequest;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ProposalResponse;
import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/proposals")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProposalController {

    @Inject
    ProposalService proposalService;

    @POST
    @Counted(description = "Quantidade de propostas criadas")
    @Timed(description = "Tempo para criar uma proposta")
    public Uni<Response> createProposal(ProposalRequest request) {

        return proposalService.analyzeProposal(request)
                .map(ProposalResponse::fromDomain)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getProposal(@PathParam("id") Long id) {
        return proposalService.findProposal(id)
                .map(ProposalResponse::fromDomain)
                .map(response -> Response.ok(response).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    public Uni<Response> deleteProposal(@PathParam("id") Long id) {
        return proposalService.deleteProposal(id)
                .replaceWith(Response.noContent().build());
    }
}