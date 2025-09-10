package br.com.techbank.proposalriskmanager.infrastructure.rest.dto;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProposalRequest {

    @NotNull(message = "Client ID é obrigatório")
    private String clientId;

    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal amount;

    @Positive(message = "Valor deve ser positivo")
    private Integer installments;

}
