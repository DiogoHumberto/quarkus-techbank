package br.com.techbank.proposalriskmanager.infrastructure.rest.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreditOptionsResponseDto {

    private List<CreditOptionResponse> creditOptions;
}
