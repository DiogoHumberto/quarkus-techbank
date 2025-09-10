package br.com.techbank.proposalriskmanager.application.service;

import br.com.techbank.proposalriskmanager.domain.exception.RiskAnalysisException;
import br.com.techbank.proposalriskmanager.domain.model.Proposal;
import br.com.techbank.proposalriskmanager.domain.ports.inbound.ProposalService;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.CreditProviderClient;
import br.com.techbank.proposalriskmanager.domain.ports.outbound.ProposalRepository;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.CreditOptionResponse;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ProposalRequest;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.logging.Log;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ProposalServiceImpl implements ProposalService {

    @Inject
    ProposalRepository repository;

    @Inject
    CreditProviderClient creditProviderClient;

    @Inject
    private MeterRegistry meterRegistry;

    // Contadores para operações de save e delete
    private Counter savedProposalCounter;
    private Counter errorProviderCreditCounter;
    private Counter deletedProposalCounter;

    @PostConstruct
    void initCounters() {
        savedProposalCounter = meterRegistry.counter("proposal.saved", "operation", "save");
        errorProviderCreditCounter = meterRegistry.counter("proposal.errorProviderCredit", "operation", "fetchCreditOptions");
        deletedProposalCounter = meterRegistry.counter("proposal.deleted", "operation", "delete");
    }

    @Override
    public Uni<Proposal> analyzeProposal(ProposalRequest request) {
        Log.info("Iniciando análise de proposta para cliente: " + request.getClientId());

        return creditProviderClient.fetchCreditOptions(request.getAmount(), request.getInstallments())
                .onItem().transformToUni(options -> {
                    if (options.isEmpty()) {
                        // Retorna uma Uni falha em vez de lançar diretamente
                        errorProviderCreditCounter.increment();
                        return Uni.createFrom().failure(new RiskAnalysisException(400, "Not found credit provider"));
                    }

                    var proposal = Proposal.builder()
                            .clientId(request.getClientId())
                            .amount(request.getAmount()).build();

                    proposal.creditOptions = CreditOptionResponse.fromDomainList(options);

                    if (!proposal.creditOptions.isEmpty()) {
                        proposal.creditOptions.forEach(option -> option.proposal = proposal);
                    }

                    Log.info("Proposta criada com " + proposal.creditOptions.size() + " opções");
                    return Uni.createFrom().item(proposal);
                })
                .call(proposal -> {
                    return repository.save(proposal)
                            .onItem().invoke(savedProposal -> {
                                // Incrementa o contador após salvar com sucesso
                                savedProposalCounter.increment();
                                Log.info("Proposta salva com ID: " + savedProposal.getId());
                            });
                })
                .onFailure().invoke(ex -> {
                   Log.error("ERRO no analyzeProposal: " + ex.getMessage());
                });
    }

    @Override
    public Uni<Proposal> findProposal(Long id) {
        return repository.findById(id);
    }

    @Override
    public Uni<List<Proposal>> findAllProposals() {
        return repository.findAllProposals();
    }

    @Override
    public Uni<Void> deleteProposal(Long id) {
        return repository.delete(id)
                .onItem().invoke(() -> {
                    // Incrementa o contador após excluir com sucesso
                    deletedProposalCounter.increment();
                    Log.info("Proposta excluída com ID: " + id);
                })
                .onFailure().invoke(ex -> {
                    Log.error("ERRO ao excluir proposta: " + ex.getMessage());
                });
    }
}
