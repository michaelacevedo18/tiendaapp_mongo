package com.tiendaapp.models.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
public class ApiError {
    private Instant timestamp;
    private int status;
    private String error;     // BAD_REQUEST, NOT_FOUND, etc.
    private String message;   // mensaje legible
    private String path;      // /api/products
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> errors;
}
