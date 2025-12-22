package br.com.techbank.proposalriskmanager.infrastructure.rest.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulatorRequest {

    @NotNull(message = "id proposta é obrigatório")
    private Long proposalId;

    @NotNull(message = "id opcao de credito é obrigatório")
    private Long creditOptionId;

}
