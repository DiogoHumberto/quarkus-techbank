package br.com.techbank.coreproposal.infrastructure.client;

import br.com.techbank.coreproposal.domain.model.Proposal;
import br.com.techbank.coreproposal.domain.ports.outbound.ProposalRiskManagerClient;
import br.com.techbank.coreproposal.infrastructure.configuration.RestClientConfig;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ProposalRiskManagerClientImpl implements ProposalRiskManagerClient {

    @Inject
    @RestClient
    ProposalRiskManagerRestClient restClient;

    @Override
    public Uni<Proposal> analyzeProposal(Proposal proposal) {
        // Implementação futura
        return Uni.createFrom().item(proposal);
    }

    @Override
    public Uni<Proposal> getProposal(String id) {
        // Implementação futura
        return Uni.createFrom().nullItem();
    }

    @RegisterRestClient(configKey = "proposal-risk-manager-api")
    @RegisterClientHeaders(RestClientConfig.class)
    public interface ProposalRiskManagerRestClient {
        @POST
        @Path("/proposals")
        Uni<Proposal> analyzeProposal(Proposal proposal);

        @GET
        @Path("/proposals/{id}")
        Uni<Proposal> getProposal(@PathParam("id") String id);
    }
}
