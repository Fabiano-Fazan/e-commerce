package com.projetos.e_commerce.catalog;

import java.time.LocalDateTime;

public record ErrorResponse(

        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
    public static ErrorResponse from(LocalDateTime timestamp, int status, String error, String message, String path) {
       return new ErrorResponse(
                timestamp,
                status,
                error,
                message,
                path
        );
    }
}
