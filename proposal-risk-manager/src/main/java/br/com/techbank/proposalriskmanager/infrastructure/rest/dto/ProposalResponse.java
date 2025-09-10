package br.com.techbank.proposalriskmanager.infrastructure.rest.dto;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProposalResponse {

    private Long id;
    private String clientId;
    private BigDecimal amount;
    private List<CreditOptionResponse> creditOptions;

    public static ProposalResponse fromDomain(Proposal proposal) {
        ProposalResponse response = new ProposalResponse();
        response.id = proposal.id;
        response.clientId = proposal.clientId;
        response.amount = proposal.amount;

        if (proposal.creditOptions != null) {
            response.creditOptions = proposal.creditOptions.stream()
                    .map(CreditOptionResponse::toDomain)
                    .collect(Collectors.toList());
        }

        return response;
    }

}
