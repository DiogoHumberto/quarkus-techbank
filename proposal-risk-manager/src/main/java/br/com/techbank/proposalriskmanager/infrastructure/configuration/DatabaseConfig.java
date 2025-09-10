package br.com.techbank.proposalriskmanager.infrastructure.configuration;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class DatabaseConfig {

    @ConfigProperty(name = "quarkus.datasource.reactive.url")
    String datasourceUrl;

    @ConfigProperty(name = "quarkus.datasource.username")
    String datasourceUsername;

    public String getConfigInfo() {
        return String.format("URL: %s, User: %s", datasourceUrl, datasourceUsername);
    }
}