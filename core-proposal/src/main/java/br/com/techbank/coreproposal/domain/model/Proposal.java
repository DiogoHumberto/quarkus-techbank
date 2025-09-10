package br.com.techbank.coreproposal.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proposal {
    private String id;
    private String clientId;
    private BigDecimal amount;
    private List<CreditOption> creditOptions;
    private String status;
    private String riskLevel;
}