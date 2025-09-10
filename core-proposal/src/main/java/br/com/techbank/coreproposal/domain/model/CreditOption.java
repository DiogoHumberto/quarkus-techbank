package br.com.techbank.coreproposal.domain.model;

import br.com.techbank.coreproposal.infrastructure.rest.dto.CreditOptionOneDto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditOption {
    private String providerId;
    private String providerName;
    private BigDecimal interestRate;
    private Integer installments;
    private BigDecimal totalAmount;
    private BigDecimal monthlyPayment;

    public static CreditOption toDomain(CreditOptionOneDto externalDto) {
        return CreditOption.builder()
                .providerId(externalDto.getId())
                .providerName(externalDto.getName())
                .interestRate(externalDto.getInterestRate())
                .installments(externalDto.getMaxInstallments())
                .totalAmount(externalDto.getTotalAmount())
                .monthlyPayment(externalDto.getMonthlyPayment())
                .build();
    }
}