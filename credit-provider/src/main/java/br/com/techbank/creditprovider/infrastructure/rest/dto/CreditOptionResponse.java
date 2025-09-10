package br.com.techbank.creditprovider.infrastructure.rest.dto;

import br.com.techbank.creditprovider.domain.model.CreditOption;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditOptionResponse {

    public Long id;
    public String providerName;
    public BigDecimal interestRate;
    public Integer installments;
    public BigDecimal totalAmount;

    public static CreditOptionResponse fromDomain(CreditOption option) {
        CreditOptionResponse response = new CreditOptionResponse();
        response.id = option.getId();
        response.providerName = option.getProviderName();
        response.interestRate = option.getInterestRate();
        response.installments = option.getInstallments();
        response.totalAmount = option.getTotalAmount();
        return response;
    }

    public static List<CreditOptionResponse> fromDomainList(List<CreditOption> options) {
        return options.stream().map(CreditOptionResponse::fromDomain).collect(Collectors.toList());
    }
}
