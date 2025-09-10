package br.com.techbank.proposalriskmanager.domain.ports.outbound;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import io.smallrye.mutiny.Uni;

import java.util.List;

public interface ProposalRepository {

    Uni<Proposal> save(Proposal proposal);

    Uni<Proposal> findById(Long id);

    Uni<Void> delete(Long id);

    Uni<List<Proposal>> findAllProposals();
}