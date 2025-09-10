package br.com.techbank.coreproposal.infrastructure.configuration;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

import java.util.UUID;

@ApplicationScoped
public class RestClientConfig implements ClientHeadersFactory {

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders,
                                                 MultivaluedMap<String, String> clientOutgoingHeaders) {
        MultivaluedMap<String, String> result = new MultivaluedHashMap<>();

        // Adiciona headers de tracing
        result.add("X-Request-ID", UUID.randomUUID().toString());
        result.add("X-Correlation-ID", UUID.randomUUID().toString());
        result.add("X-Forwarded-By", "core-proposal-orchestrator");

        return result;
    }
}
