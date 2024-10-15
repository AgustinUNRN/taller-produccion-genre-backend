package com.taller.produccion2.tallerproducciongenre.controllers;

import com.taller.produccion2.tallerproducciongenre.exceptions.BadRequestException;
import com.taller.produccion2.tallerproducciongenre.utils.ResourceBundle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice
@Slf4j
public class ExceptionController {
    private final ResourceBundle resourceBundle;

    public ExceptionController(ResourceBundle resourceBundle) {
        this.resourceBundle = resourceBundle;
    }

    @ExceptionHandler(value = {DataIntegrityViolationException.class})
    public ResponseEntity<?> handleConflict(DataIntegrityViolationException ex) {
        ProblemDetail result = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        result.setDetail("Ups, ocurrio un inconveniente");
        result.setTitle("Si el problema persiste, contacte al administrador del sistema");
        result.setType(URI.create("https://httpstatuses.com/500"));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }

    @ExceptionHandler(value = {RuntimeException.class})
    public ResponseEntity<?> runtimeException(RuntimeException ex) {
        log.error("Error inesperado en RuntimeException", ex);
        ProblemDetail result = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        result.setTitle("Ups, algo salio mal");
        result.setDetail("Ocurrio un inconveniente inesperado");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }

    @ExceptionHandler(value = {TransactionSystemException.class})
    public ResponseEntity<?> transactionSystemException(TransactionSystemException ex) {
        ProblemDetail result = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        result.setDetail(ex.getCause().getCause().toString());
        result.setTitle("Ups, algo salio mal");
        result.setType(URI.create("https://httpstatuses.com/400"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    @ExceptionHandler(value = {BadRequestException.class})
    public ResponseEntity<ProblemDetail> badRequestException(BadRequestException ex) {
        ProblemDetail result = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        result.setDetail(getErrorMessage(ex.getMessage()));
        result.setTitle("Ups, algo salio mal");
        result.setType(URI.create("https://httpstatuses.com/400"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(MethodArgumentNotValidException ex) {
        var fieldErrors = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).toList();
        StringBuilder errors = new StringBuilder();
        fieldErrors.forEach(errorKey -> errors.append(getErrorMessage(errorKey)).append(","));
        errors.deleteCharAt(errors.length() - 1);
        ProblemDetail result = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        result.setDetail(errors.toString());
        var title = fieldErrors.size() > 1 ? "Hay algunos problemas de validacion" : "Hay un problema de validacion";
        result.setTitle(title);
        result.setType(URI.create("https://httpstatuses.com/400"));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.toString());
    }

    private String getErrorMessage(String errorKey) {
        var message = resourceBundle.getMessage(errorKey);
        log.error("Mensaje de error obtenido: {}", message);
        return message;
    }
}
