package br.com.techbank.proposalriskmanager.application.service;

import br.com.techbank.proposalriskmanager.domain.exception.RiskAnalysisException;
import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.domain.ports.inbound.ProposalService;
import br.com.techbank.proposalriskmanager.domain.ports.inbound.SimulatorService;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.CreditProviderClient;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.ProposalRepository;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.CreditOptionResponse;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ProposalRequest;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.SimulatorRequest;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.logging.Log;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class SimulatorServiceImpl implements SimulatorService {


    @Override
    public Uni<Proposal> create(SimulatorRequest request) {
        return null;

    }
}
