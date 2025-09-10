package br.com.techbank.proposalriskmanager.infrastructure.client;

import br.com.techbank.proposalriskmanager.domain.model.CreditOption;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.CreditProviderClient;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.CreditOptionResponse;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.CreditOptionsResponseDto;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ReactiveCreditProviderClient implements CreditProviderClient {

    @Inject
    @RestClient
    CreditProviderApi creditProviderApi;

    @Override
    public Uni<List<CreditOptionResponse>> fetchCreditOptions(BigDecimal proposalAmount, Integer installments) {

        // Retorna diretamente a lista de creditOptions do DTO
        return creditProviderApi.getCreditOptions(proposalAmount, installments)
                .onItem().transform(CreditOptionsResponseDto::getCreditOptions)
                .onFailure().retry().atMost(3); // Exemplo de retry com até 3 tentativas
    }

    // Interface do cliente REST para a API externa
    @RegisterRestClient(configKey = "credit-provider-api")
    @Path("/orchestrator/eligible")
    public interface CreditProviderApi {
        @GET
        @Consumes(MediaType.APPLICATION_JSON)
        @Produces(MediaType.APPLICATION_JSON)
        Uni<CreditOptionsResponseDto> getCreditOptions(
                @QueryParam("proposalAmount") BigDecimal proposalAmount,
                @QueryParam("installments") Integer installments
        );
    }
}
