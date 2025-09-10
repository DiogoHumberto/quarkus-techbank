package br.com.techbank.creditprovider.domain.ports.outbound;

import br.com.techbank.creditprovider.domain.model.CreditOption;
import io.smallrye.mutiny.Uni;
import java.math.BigDecimal;
import java.util.List;

public interface ExternalCreditService {
    Uni<List<CreditOption>> simulateCreditOptions(BigDecimal proposalAmount);
}
