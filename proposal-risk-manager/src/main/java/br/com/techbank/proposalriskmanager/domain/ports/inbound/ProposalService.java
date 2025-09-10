package br.com.techbank.proposalriskmanager.domain.ports.inbound;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ProposalRequest;
import io.smallrye.mutiny.Uni;

import java.util.List;

public interface ProposalService {

    Uni<Proposal> analyzeProposal(ProposalRequest request);

    Uni<Proposal> findProposal(Long id);

    Uni<Void> deleteProposal(Long id);

    Uni<List<Proposal>> findAllProposals();
}
