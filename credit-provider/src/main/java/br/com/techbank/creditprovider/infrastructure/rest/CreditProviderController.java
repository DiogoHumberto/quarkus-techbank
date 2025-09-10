package br.com.techbank.creditprovider.infrastructure.rest;

import br.com.techbank.creditprovider.domain.model.CreditProvider;
import br.com.techbank.creditprovider.domain.ports.inbound.CreditProviderService;
import br.com.techbank.creditprovider.infrastructure.rest.dto.CreditOptionResponse;
import br.com.techbank.creditprovider.infrastructure.rest.dto.CreditProviderRequest;
import br.com.techbank.creditprovider.infrastructure.rest.dto.CreditProviderResponse;
import br.com.techbank.creditprovider.infrastructure.rest.dto.ErrorResponse;
import io.quarkus.hibernate.reactive.panache.common.WithSession;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.math.BigDecimal;

@Path("/credit-providers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CreditProviderController {

    @Inject
    CreditProviderService creditProviderService;


    @GET
    @Path("/eligible")
    @WithTransaction
    public Uni<Response> getEligibleProviders(
            @QueryParam("proposalAmount") BigDecimal proposalAmount,
            @QueryParam("installments") Integer installments) {

        if (proposalAmount == null) {
            ErrorResponse error = new ErrorResponse("proposalAmount é obrigatório",
                    Response.Status.BAD_REQUEST.getStatusCode());
            return Uni.createFrom().item(Response.status(Response.Status.BAD_REQUEST).entity(error).build());
        }


        return creditProviderService.getEligibleProviders(proposalAmount, installments)
                .map(providers -> Response.ok(providers).build())
                .onFailure(IllegalArgumentException.class).recoverWithItem(error ->
                        Response.status(Response.Status.BAD_REQUEST).entity(error.getMessage()).build())
                .onFailure().recoverWithItem(error ->
                        Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Erro interno").build());
    }

    @GET
    @Path("/options")
    public Uni<Response> getCreditOptions(@QueryParam("proposalAmount") BigDecimal proposalAmount) {
        if (proposalAmount == null) {
            return Uni.createFrom().item(Response.status(Response.Status.BAD_REQUEST)
                    .entity("proposalAmount é obrigatório").build());
        }

        return creditProviderService.getCreditOptions(proposalAmount)
                .map(options -> Response.ok(CreditOptionResponse.fromDomainList(options)).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.INTERNAL_SERVER_ERROR).build());
    }

    @POST
    @WithTransaction
    public Uni<Response> createProvider(CreditProviderRequest request) {
        CreditProvider provider = request.toDomain();
        return creditProviderService.createProvider(provider)
                .map(CreditProviderResponse::fromDomain)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.INTERNAL_SERVER_ERROR).build());
    }

    @GET
    @Path("/{id}")
    @WithSession
    public Uni<Response> getProvider(@PathParam("id") Long id) {
        return creditProviderService.getProvider(id)
                .map(CreditProviderResponse::fromDomain)
                .map(response -> Response.ok(response).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @WithSession
    public Uni<Response> getAllProviders() {
        return creditProviderService.getAllProviders()
                .map(providers -> providers.stream().map(CreditProviderResponse::fromDomain).toList())
                .map(response -> Response.ok(response).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.INTERNAL_SERVER_ERROR).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> updateProvider(@PathParam("id") Long id, CreditProviderRequest request) {
        CreditProvider provider = request.toDomain();
        return creditProviderService.updateProvider(id, provider)
                .map(CreditProviderResponse::fromDomain)
                .map(response -> Response.ok(response).build())
                .onFailure().recoverWithItem(Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> deleteProvider(@PathParam("id") Long id) {
        return creditProviderService.deleteProvider(id)
                .replaceWith(Response.noContent().build())
                .onFailure().recoverWithItem(Response.status(Response.Status.NOT_FOUND).build());
    }
}
