package br.com.techbank.creditprovider.infrastructure.client;

import br.com.techbank.creditprovider.domain.model.CreditOption;
import br.com.techbank.creditprovider.domain.ports.outbound.ExternalCreditService;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@ApplicationScoped
public class ExternalCreditServiceImpl implements ExternalCreditService {

    private Random random = new Random();

    @Override
    public Uni<List<CreditOption>> simulateCreditOptions(BigDecimal proposalAmount) {
        // Simula algumas opções de crédito baseadas no valor da proposta
        CreditOption option1 = new CreditOption();
        option1.setId(1L);
        option1.setProviderName("Banco A");
        option1.setInterestRate(new BigDecimal("1.99"));
        option1.setInstallments(24);
        option1.setTotalAmount(calculateTotal(proposalAmount, option1.getInterestRate(), option1.getInstallments()));

        CreditOption option2 = new CreditOption();
        option2.setId(2L);
        option2.setProviderName("Banco B");
        option2.setInterestRate(new BigDecimal("2.19"));
        option2.setInstallments(36);
        option2.setTotalAmount(calculateTotal(proposalAmount, option2.getInterestRate(), option2.getInstallments()));

        CreditOption option3 = new CreditOption();
        option3.setId(3L);
        option3.setProviderName("Banco C");
        option3.setInterestRate(new BigDecimal("1.79"));
        option3.setInstallments(12);
        option3.setTotalAmount(calculateTotal(proposalAmount, option3.getInterestRate(), option3.getInstallments()));

        return Uni.createFrom().item(List.of(option1, option2, option3));
    }

    private BigDecimal calculateTotal(BigDecimal amount, BigDecimal rate, Integer installments) {
        // Fórmula simplificada: total = amount + (amount * rate * installments / 100)
        BigDecimal interest = amount.multiply(rate).multiply(BigDecimal.valueOf(installments)).divide(BigDecimal.valueOf(100));
        return amount.add(interest);
    }

    public Random getRandom() {
        return random;
    }

    public void setRandom(Random random) {
        this.random = random;
    }
}
