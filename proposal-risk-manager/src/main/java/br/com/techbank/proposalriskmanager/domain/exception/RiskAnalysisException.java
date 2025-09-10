package br.com.techbank.proposalriskmanager.domain.exception;

import lombok.Getter;

@Getter
public class RiskAnalysisException extends RuntimeException {

    private final Integer errorCode;

    public RiskAnalysisException(Integer errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public RiskAnalysisException(Integer errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

}
