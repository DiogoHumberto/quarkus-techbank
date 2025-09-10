package br.com.techbank.proposalriskmanager.infrastructure.repository;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.ProposalRepository;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ReactiveProposalRepository implements ProposalRepository, PanacheRepository<Proposal> {

    @Override
    public Uni<Proposal> save(Proposal proposal) {
        return persist(proposal);
    }

    @Override
    public Uni<Proposal> findById(Long id) {
        return find("id", id).firstResult();
    }

    @Override
    public Uni<Void> delete(Long id) {
        return deleteById(id)
                .onItem().transform(deleteResult -> null);
    }

    @Override
    public Uni<List<Proposal>> findAllProposals() {
        return listAll();
    }
}
