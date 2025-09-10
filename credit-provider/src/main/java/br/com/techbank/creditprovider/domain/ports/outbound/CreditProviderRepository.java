package br.com.techbank.creditprovider.domain.ports.outbound;

import br.com.techbank.creditprovider.domain.model.CreditProvider;
import io.smallrye.mutiny.Uni;

import java.math.BigDecimal;
import java.util.List;

public interface CreditProviderRepository {
    Uni<CreditProvider> save(CreditProvider provider);
    Uni<CreditProvider> findById(Long id);
    Uni<List<CreditProvider>> findAllCreditProvider();
    Uni<Void> delete(Long id);
    Uni<CreditProvider> update(Long id, CreditProvider provider);

    Uni<List<CreditProvider>> findEligibleProviders(BigDecimal proposalAmount, Integer installments);
}