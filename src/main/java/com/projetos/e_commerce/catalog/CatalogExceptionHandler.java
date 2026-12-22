package com.projetos.e_commerce.catalog;

import com.projetos.e_commerce.catalog.category.CategoryNotFoundException;
import com.projetos.e_commerce.catalog.category.DuplicateCategoryException;
import com.projetos.e_commerce.catalog.category.LinkedCategoryException;
import com.projetos.e_commerce.catalog.product.ProductNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class CatalogExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(HttpServletRequest request, RuntimeException ex) {
        log.error("Unexpected error on {}", request.getRequestURI(), ex);
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred.",
                request);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpServletRequest request, HttpMessageNotReadableException ex) {
        log.error("Invalid request body.", ex);
        return buildErrorResponse(HttpStatus.BAD_REQUEST,
                "Invalid request body.",
                request);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(HttpServletRequest request, MethodArgumentTypeMismatchException ex) {
        log.error("Invalid parameter type.", ex);
        return buildErrorResponse(HttpStatus.BAD_REQUEST,
                "Invalid parameter type.",
                request);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFoundException(HttpServletRequest request, ProductNotFoundException ex) {
        log.error("Product not found.", ex);
        return buildErrorResponse(HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFoundException(HttpServletRequest request, CategoryNotFoundException ex) {
        log.error("Category not found.", ex);
        return buildErrorResponse(HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request);
    }

    @ExceptionHandler(LinkedCategoryException.class)
    public ResponseEntity<ErrorResponse> handleLinkedCategoryException(HttpServletRequest request, LinkedCategoryException ex) {
        log.error("Linked category found.", ex);
        return buildErrorResponse(HttpStatus.CONFLICT,
                ex.getMessage(),
                request);
    }

    @ExceptionHandler(DuplicateCategoryException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateCategoryException(HttpServletRequest request, DuplicateCategoryException ex) {
        log.error("Duplicate category found.", ex);
            return buildErrorResponse(HttpStatus.CONFLICT,
                ex.getMessage(),
                request);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String message, HttpServletRequest request) {
        ErrorResponse errorResponse = ErrorResponse.from(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(errorResponse);
    }
}