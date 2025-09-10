package br.com.techbank.coreproposal.infrastructure.client;

import br.com.techbank.coreproposal.domain.model.CreditOption;
import br.com.techbank.coreproposal.domain.ports.outbound.CreditProviderClient;
import br.com.techbank.coreproposal.infrastructure.rest.dto.CreditOptionOneDto;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ApplicationScoped
public class CreditProviderClientImpl implements CreditProviderClient {

    @Inject
    @RestClient
    CreditProviderRestClient restClient;

    @Override
    public Uni<List<CreditOption>> getEligibleOptions(Map<String, String> queryParams) {

        // Converter Map para MultivaluedMap
        MultivaluedMap<String, String> multiMap = new MultivaluedHashMap<>();
        queryParams.forEach(multiMap::add);

        return restClient.getEligibleOptions(multiMap)
                .onItem().transform(options ->
                        options.stream()
                                .map(CreditOption::toDomain)
                                .collect(Collectors.toList())
                );
    }


    @RegisterRestClient(configKey = "credit-provider-api")
    @RegisterClientHeaders(AllHeadersFactory.class)
    public interface CreditProviderRestClient {

        @GET
        @Path("/credit-providers/eligible")
        @Consumes(MediaType.APPLICATION_JSON)
        @Produces(MediaType.APPLICATION_JSON)
        Uni<List<CreditOptionOneDto>> getEligibleOptions(@QueryParam("") MultivaluedMap<String, String> queryParams);
    }




}