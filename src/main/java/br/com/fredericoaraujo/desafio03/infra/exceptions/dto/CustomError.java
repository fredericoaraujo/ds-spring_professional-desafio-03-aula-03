package br.com.fredericoaraujo.desafio03.infra.exceptions.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomError {
    private Instant timestamp;
    private Integer status;
    private String message;
    private String uri;
    private List<FieldErrorDTO> fieldErrors;

    public CustomError(Instant timestamp, Integer status, String message, String uri) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.uri = uri;
    }

    public CustomError(Instant timestamp, Integer status, String message, String uri, List<FieldErrorDTO> fieldErrors) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.uri = uri;
        this.fieldErrors = fieldErrors;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getUri() {
        return uri;
    }

    public List<FieldErrorDTO> getFieldErrors() {
        return fieldErrors;
    }
}
