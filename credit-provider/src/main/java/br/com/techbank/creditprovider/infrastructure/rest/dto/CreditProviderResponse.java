package br.com.techbank.creditprovider.infrastructure.rest.dto;

import br.com.techbank.creditprovider.domain.model.CreditProvider;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditProviderResponse {
    public Long id;
    public String name;
    public BigDecimal minAmount;
    public BigDecimal maxAmount;
    public BigDecimal interestRate;
    public Integer maxInstallments;

    public static CreditProviderResponse fromDomain(CreditProvider provider) {
        CreditProviderResponse response = new CreditProviderResponse();
        response.id = provider.getId();
        response.name = provider.getName();
        response.minAmount = provider.getMinAmount();
        response.maxAmount = provider.getMaxAmount();
        response.interestRate = provider.getInterestRate();
        response.maxInstallments = provider.getMaxInstallments();
        return response;
    }
}
