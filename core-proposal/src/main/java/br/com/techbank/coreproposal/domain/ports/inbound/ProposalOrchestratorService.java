package br.com.techbank.coreproposal.domain.ports.inbound;

import br.com.techbank.coreproposal.domain.model.CreditOption;
import io.smallrye.mutiny.Uni;
import org.jboss.resteasy.reactive.server.spi.ServerHttpRequest;

import java.util.List;
import java.util.Map;

public interface ProposalOrchestratorService {
    Uni<List<CreditOption>> checkEligibility(Map<String, String> queryParams);
}