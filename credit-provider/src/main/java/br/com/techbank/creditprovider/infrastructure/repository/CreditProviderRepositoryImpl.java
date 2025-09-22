package br.com.techbank.creditprovider.infrastructure.repository;

import br.com.techbank.creditprovider.domain.model.CreditProvider;
import br.com.techbank.creditprovider.domain.ports.outbound.CreditProviderRepository;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.quarkus.panache.common.Parameters;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class CreditProviderRepositoryImpl implements CreditProviderRepository, PanacheRepository<CreditProvider> {

    @WithTransaction
    @Override
    public Uni<CreditProvider> save(CreditProvider provider) {
        return persist(provider);
    }

    @WithTransaction
    @Override
    public Uni<CreditProvider> findById(Long id) {
        return find("id", id).firstResult();
    }

    @WithTransaction
    @Override
    public Uni<List<CreditProvider>> findAllCreditProvider() {
        return listAll();
    }

    @WithTransaction
    @Override
    public Uni<Void> delete(Long id) {
        return deleteById(id)
                .onItem().ignore().andContinueWithNull();
    }

    @WithTransaction
    @Override
    public Uni<CreditProvider> update(Long id, CreditProvider provider) {
        return findById(id)
                .onItem().transformToUni(existing -> {
                    if (existing == null) {
                        throw new RuntimeException("Provider not found");
                    }
                    existing.setName(provider.getName());
                    existing.setMinAmount(provider.getMinAmount());
                    existing.setMaxAmount(provider.getMaxAmount());
                    existing.setInterestRate(provider.getInterestRate());
                    existing.setMaxInstallments(provider.getMaxInstallments());
                    return persist(existing);
                });
    }

    @WithTransaction
    @Override
    public Uni<List<CreditProvider>> findEligibleProviders(BigDecimal proposalAmount, Integer installments) {
        String query = """
        (minAmount IS NULL OR minAmount <= :proposalAmount) 
        AND (maxAmount IS NULL OR maxAmount >= :proposalAmount)
        """;

        Parameters parameters = Parameters.with("proposalAmount", proposalAmount);

        if (installments != null) {
            query += " AND (maxInstallments IS NULL OR maxInstallments >= :installments)";
            parameters = parameters.and("installments", installments);
        }

        // Ordena por melhor taxa de juros (opcional)
        query += " ORDER BY interestRate ASC";

        return find(query, parameters).list();
    }

}
