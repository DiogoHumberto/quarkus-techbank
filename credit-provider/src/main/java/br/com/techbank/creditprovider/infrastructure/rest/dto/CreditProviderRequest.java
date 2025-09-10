package br.com.techbank.creditprovider.infrastructure.rest.dto;

import br.com.techbank.creditprovider.domain.model.CreditProvider;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditProviderRequest {
    @NotNull
    public String name;

    public BigDecimal minAmount;
    public BigDecimal maxAmount;
    public BigDecimal interestRate;
    public Integer maxInstallments;

    public CreditProvider toDomain() {
        CreditProvider provider = new CreditProvider();
        provider.setName(this.name);
        provider.setMinAmount(this.minAmount);
        provider.setMaxAmount(this.maxAmount);
        provider.setInterestRate(this.interestRate);
        provider.setMaxInstallments(this.maxInstallments);
        return provider;
    }
}
