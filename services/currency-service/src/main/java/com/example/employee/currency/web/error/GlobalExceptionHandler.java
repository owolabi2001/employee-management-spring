package com.example.employee.currency.web.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiValidationErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        List<ApiValidationErrorResponse.FieldMessage> violations = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> new ApiValidationErrorResponse.FieldMessage(fe.getField(), fe.getDefaultMessage()))
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiValidationErrorResponse("Validation failed", 400, violations));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ApiValidationErrorResponse> handleHandlerMethodValidation(HandlerMethodValidationException ex) {
        List<ApiValidationErrorResponse.FieldMessage> violations = new ArrayList<>();
        for (var result : ex.getParameterValidationResults()) {
            String param = result.getMethodParameter().getParameterName();
            for (var err : result.getResolvableErrors()) {
                violations.add(new ApiValidationErrorResponse.FieldMessage(param, err.getDefaultMessage()));
            }
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiValidationErrorResponse("Validation failed", 400, violations));
    }
}
