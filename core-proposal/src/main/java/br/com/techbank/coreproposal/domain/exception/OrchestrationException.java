package br.com.techbank.coreproposal.domain.exception;

public class OrchestrationException extends RuntimeException {
    public OrchestrationException(String message) {
        super(message);
    }

    public OrchestrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
