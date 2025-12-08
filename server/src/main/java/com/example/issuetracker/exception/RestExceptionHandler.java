package com.example.issuetracker.exception;

import com.example.issuetracker.dto.ErrorResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAll(Exception ex) {
        ErrorResponse er = new ErrorResponse();
        er.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        er.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        er.setMessage(ex.getMessage());
        return new ResponseEntity<>(er, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, WebRequest request) {
        BindingResult br = ex.getBindingResult();
        List<ErrorResponse.FieldError> fields = br.getFieldErrors().stream()
                .map(f -> new ErrorResponse.FieldError(f.getField(), f.getDefaultMessage()))
                .collect(Collectors.toList());
        ErrorResponse er = new ErrorResponse();
        er.setStatus(HttpStatus.BAD_REQUEST.value());
        er.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());
        er.setMessage("Validation failed");
        er.setFieldErrors(fields);
        return new ResponseEntity<>(er, new HttpHeaders(), HttpStatus.BAD_REQUEST);
    }
}

