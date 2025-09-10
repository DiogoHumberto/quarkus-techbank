package br.com.techbank.creditprovider.infrastructure.rest.util;

import br.com.techbank.creditprovider.infrastructure.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;

public class ResponseUtil {

    public static Response badRequest(String message) {
        ErrorResponse error = new ErrorResponse(message, Response.Status.BAD_REQUEST.getStatusCode());
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }

    public static Response notFound(String message) {
        ErrorResponse error = new ErrorResponse(message, Response.Status.NOT_FOUND.getStatusCode());
        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .build();
    }

    public static Response internalError(String message) {
        ErrorResponse error = new ErrorResponse(message, Response.Status.INTERNAL_SERVER_ERROR.getStatusCode());
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(error)
                .build();
    }

    public static Response fromException(Throwable throwable, Integer status) {
        ErrorResponse error = new ErrorResponse(
                throwable.getMessage(),
                throwable.getClass().getSimpleName(),
                status
        );
        return Response.status(status)
                .entity(error)
                .build();
    }
}