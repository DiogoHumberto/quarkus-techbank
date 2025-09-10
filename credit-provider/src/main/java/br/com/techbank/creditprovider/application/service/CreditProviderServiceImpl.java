package br.com.techbank.creditprovider.application.service;

import br.com.techbank.creditprovider.domain.model.CreditOption;
import br.com.techbank.creditprovider.domain.model.CreditProvider;
import br.com.techbank.creditprovider.domain.ports.inbound.CreditProviderService;
import br.com.techbank.creditprovider.domain.ports.outbound.CreditProviderRepository;
import br.com.techbank.creditprovider.domain.ports.outbound.ExternalCreditService;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.hibernate.service.spi.ServiceException;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class CreditProviderServiceImpl implements CreditProviderService {

    @Inject
    CreditProviderRepository repository;

    @Inject
    ExternalCreditService externalCreditService;

    @Override
    public Uni<List<CreditOption>> getCreditOptions(BigDecimal proposalAmount) {
        return externalCreditService.simulateCreditOptions(proposalAmount);
    }

    @Override
    public Uni<CreditProvider> createProvider(CreditProvider provider) {
        return repository.save(provider);
    }

    @Override
    public Uni<CreditProvider> getProvider(Long id) {
        return repository.findById(id);
    }

    @Override
    public Uni<List<CreditProvider>> getAllProviders() {
        return repository.findAllCreditProvider();
    }

    @Override
    public Uni<CreditProvider> updateProvider(Long id, CreditProvider provider) {
        return repository.update(id, provider);
    }

    @Override
    public Uni<Void> deleteProvider(Long id) {
        return repository.delete(id);
    }

    @Override
    public Uni<List<CreditProvider>> getEligibleProviders(BigDecimal proposalAmount, Integer installments) {
        if (proposalAmount == null || proposalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return Uni.createFrom().failure(new IllegalArgumentException("Valor da proposta deve ser positivo"));
        }

        if (installments != null && installments <= 0) {
            throw new IllegalArgumentException("Número de parcelas deve ser positivo");
        }

        return repository.findEligibleProviders(proposalAmount, installments)
                .onItem().transform(creditOptions -> {
                    creditOptions.forEach(option -> option.setTotalAmount(proposalAmount));
                    return creditOptions;
                })
                .onFailure().recoverWithUni(failure -> {
                    // Lógica de recuperação de erro
                    return Uni.createFrom().failure(new ServiceException("Falha ao processar provedores", failure));
                });
    }
}
