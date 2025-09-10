package br.com.techbank.creditprovider.domain.ports.inbound;

import br.com.techbank.creditprovider.domain.model.CreditOption;
import br.com.techbank.creditprovider.domain.model.CreditProvider;
import io.smallrye.mutiny.Uni;
import java.math.BigDecimal;
import java.util.List;

public interface CreditProviderService {
    Uni<List<CreditOption>> getCreditOptions(BigDecimal proposalAmount);
    Uni<CreditProvider> createProvider(CreditProvider provider);
    Uni<CreditProvider> getProvider(Long id);
    Uni<List<CreditProvider>> getAllProviders();
    Uni<CreditProvider> updateProvider(Long id, CreditProvider provider);
    Uni<Void> deleteProvider(Long id);

    Uni<List<CreditProvider>> getEligibleProviders(BigDecimal proposalAmount, Integer installments);
}
