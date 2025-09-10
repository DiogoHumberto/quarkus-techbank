package br.com.techbank.proposalriskmanager.infrastructure.rest.exception;

import br.com.techbank.proposalriskmanager.domain.exception.RiskAnalysisException;
import br.com.techbank.proposalriskmanager.infrastructure.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.util.UUID;

@Provider
public class RiskAnalysisExceptionMapper {

    @ServerExceptionMapper
    public RestResponse<ErrorResponse> mapRiskAnalysisException(RiskAnalysisException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                ex.getMessage(),
                ex.getErrorCode()
        );

        return RestResponse.status(Response.Status.fromStatusCode(ex.getErrorCode()), errorResponse);
    }
}
