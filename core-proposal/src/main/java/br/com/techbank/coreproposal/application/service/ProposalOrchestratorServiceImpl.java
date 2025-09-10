package br.com.techbank.coreproposal.application.service;

import br.com.techbank.coreproposal.domain.model.CreditOption;
import br.com.techbank.coreproposal.domain.ports.inbound.ProposalOrchestratorService;
import br.com.techbank.coreproposal.domain.ports.outbound.CreditProviderClient;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.resteasy.reactive.server.spi.ServerHttpRequest;

import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ProposalOrchestratorServiceImpl implements ProposalOrchestratorService {

    @Inject
    CreditProviderClient creditProviderClient;

    @Override
    public Uni<List<CreditOption>> checkEligibility(Map<String, String> queryParams) {
        return creditProviderClient.getEligibleOptions(queryParams);
    }
}