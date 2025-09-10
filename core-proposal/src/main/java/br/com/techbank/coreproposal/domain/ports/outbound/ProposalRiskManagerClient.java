package br.com.techbank.coreproposal.domain.ports.outbound;

import br.com.techbank.coreproposal.domain.model.Proposal;
import io.smallrye.mutiny.Uni;

public interface ProposalRiskManagerClient {
    Uni<Proposal> analyzeProposal(Proposal proposal);
    Uni<Proposal> getProposal(String id);
}
