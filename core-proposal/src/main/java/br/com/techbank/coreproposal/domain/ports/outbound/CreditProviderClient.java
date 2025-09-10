package br.com.techbank.coreproposal.domain.ports.outbound;

import br.com.techbank.coreproposal.domain.model.CreditOption;
import io.smallrye.mutiny.Uni;
import org.jboss.resteasy.reactive.server.spi.ServerHttpRequest;

import java.util.List;
import java.util.Map;

public interface CreditProviderClient {
    Uni<List<CreditOption>> getEligibleOptions(Map<String, String> queryParams);
}