package br.com.techbank.coreproposal.infrastructure.rest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreditOptionOneDto {
    private String id;
    private String name;
    private BigDecimal interestRate;
    private Integer maxInstallments;
    private BigDecimal totalAmount;
    private BigDecimal monthlyPayment;


}