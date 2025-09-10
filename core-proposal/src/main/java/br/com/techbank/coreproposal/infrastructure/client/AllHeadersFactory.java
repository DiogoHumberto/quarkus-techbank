package br.com.techbank.coreproposal.infrastructure.client;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

import java.util.UUID;

@ApplicationScoped
public class AllHeadersFactory implements ClientHeadersFactory {

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders,
                                                 MultivaluedMap<String, String> clientOutgoingHeaders) {
        MultivaluedMap<String, String> result = new MultivaluedHashMap<>();

        // Repassa TODOS os headers da requisição original
        if (incomingHeaders != null) {
            result.putAll(incomingHeaders);
        }

        // Adiciona headers de tracing se não existirem
        if (!result.containsKey("X-Request-ID")) {
            result.putSingle("X-Request-ID", UUID.randomUUID().toString());
        }
        if (!result.containsKey("X-Correlation-ID")) {
            result.putSingle("X-Correlation-ID", UUID.randomUUID().toString());
        }

        // Header identificando o orchestrator
        result.putSingle("X-Forwarded-By", "core-proposal-orchestrator");

        return result;
    }
}
