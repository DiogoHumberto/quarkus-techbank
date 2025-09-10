package br.com.techbank.creditprovider.domain.exception;

public class CreditProviderException extends RuntimeException {
    public CreditProviderException(String message) {
        super(message);
    }

    public CreditProviderException(String message, Throwable cause) {
        super(message, cause);
    }
}
