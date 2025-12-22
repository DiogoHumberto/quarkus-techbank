package br.com.techbank.proposalriskmanager.domain.ports.inbound;

import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.SimulatorRequest;
import io.smallrye.mutiny.Uni;

public interface SimulatorService {

    Uni<Proposal> create(SimulatorRequest request);
}
