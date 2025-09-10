package br.com.techbank.creditprovider.infrastructure.rest.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.Instant;


@Getter
@Setter
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    private String message;
    private String error;
    private Integer status;
    private Instant timestamp;
    private String path;

    // Construtores
    public ErrorResponse() {
        this.timestamp = Instant.now();
    }

    public ErrorResponse(String message, Integer status) {
        this();
        this.message = message;
        this.status = status;
    }

    public ErrorResponse(String message, String error, Integer status) {
        this();
        this.message = message;
        this.error = error;
        this.status = status;
    }

}