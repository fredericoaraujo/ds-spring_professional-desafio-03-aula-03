package br.com.fredericoaraujo.desafio03.infra.exceptions.controller;

import br.com.fredericoaraujo.desafio03.infra.exceptions.NotFoundException;
import br.com.fredericoaraujo.desafio03.infra.exceptions.dto.CustomError;
import br.com.fredericoaraujo.desafio03.infra.exceptions.dto.FieldErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class ControllerAdviceCustom {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<CustomError> notFoundException(NotFoundException ex, HttpServletRequest request) {
        HttpStatus notFound = HttpStatus.NOT_FOUND;
        CustomError customError = new CustomError(
                Instant.now(),
                notFound.value(),
                ex.getMessage(),
                request.getRequestURI().toLowerCase());
        return ResponseEntity.status(notFound).body(customError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> methodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_CONTENT;
        List<FieldErrorDTO> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> new FieldErrorDTO(err.getField(), err.getDefaultMessage()))
                .toList();

        CustomError body = new CustomError(
                Instant.now(),
                status.value(),
                "Dados inválidos",
                request.getRequestURI(),
                fieldErrors);
        return ResponseEntity.status(status).body(body);
    }

}
