package br.com.techbank.proposalriskmanager.infrastructure.repository;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.ProposalRepository;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.quarkus.hibernate.reactive.panache.common.WithSession;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ReactiveProposalRepository implements ProposalRepository, PanacheRepository<Proposal> {

    @WithTransaction
    @Override
    public Uni<Proposal> save(Proposal proposal) {
        return persist(proposal);
    }

    @WithSession
    @Override
    public Uni<Proposal> findById(Long id) {
        // Alternativa com Panache query
        return find("FROM Proposal p LEFT JOIN FETCH p.creditOptions WHERE p.id = ?1", id)
                .firstResult();
    }

    @WithTransaction
    @Override
    public Uni<Void> delete(Long id) {
        return deleteById(id)
                .onItem().transform(deleteResult -> null);
    }

    @WithSession
    @Override
    public Uni<List<Proposal>> findAllProposals() {
        return listAll();
    }
}
