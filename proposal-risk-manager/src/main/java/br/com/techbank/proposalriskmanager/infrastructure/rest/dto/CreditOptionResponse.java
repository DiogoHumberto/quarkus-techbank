package br.com.techbank.proposalriskmanager.infrastructure.rest.dto;

import br.com.techbank.proposalriskmanager.domain.model.CreditOption;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreditOptionResponse {
    public Long id;
    public String providerName;
    public BigDecimal interestRate;
    public Integer installments;
    public BigDecimal totalAmount;

    public static CreditOptionResponse toDomain(CreditOption domain) {

        return CreditOptionResponse.builder()
                .id(domain.getId())
                .providerName(domain.getProviderName())
                .interestRate(domain.getInterestRate())
                .installments(domain.getInstallments())
                .totalAmount(domain.getTotalAmount())
                .build();
    }

    public static CreditOption fromDomain(CreditOptionResponse reponse) {
        return CreditOption.builder()
                .providerName(reponse.getProviderName())
                .interestRate(reponse.getInterestRate())
                .installments(reponse.getInstallments())
                .totalAmount(reponse.getTotalAmount())
                .build();
    }

    public static List<CreditOptionResponse> toDomainList(List<CreditOption> options) {
        return options.stream().map(CreditOptionResponse::toDomain).collect(Collectors.toList());
    }

    public static List<CreditOption> fromDomainList(List<CreditOptionResponse> options) {
        return options.stream().map(CreditOptionResponse::fromDomain).collect(Collectors.toList());
    }
}
