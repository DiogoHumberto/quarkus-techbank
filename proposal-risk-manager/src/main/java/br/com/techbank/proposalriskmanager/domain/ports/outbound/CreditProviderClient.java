package br.com.techbank.proposalriskmanager.domain.ports.outbound;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.domain.model.CreditOption;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.CreditOptionResponse;
import io.smallrye.mutiny.Uni;

import java.math.BigDecimal;
import java.util.List;

public interface CreditProviderClient {
    Uni<List<CreditOptionResponse>> fetchCreditOptions(BigDecimal proposalAmount, Integer installments);
}
