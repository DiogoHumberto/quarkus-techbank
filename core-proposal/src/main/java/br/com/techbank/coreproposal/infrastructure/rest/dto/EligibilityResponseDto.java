package br.com.techbank.coreproposal.infrastructure.rest.dto;

import br.com.techbank.coreproposal.domain.model.CreditOption;
import lombok.*;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EligibilityResponseDto {
    private List<CreditOption> creditOptions;

    public static EligibilityResponseDto fromDomain(List<CreditOption> options) {
       return EligibilityResponseDto.builder()
               .creditOptions(options)
               .build();
    }

}