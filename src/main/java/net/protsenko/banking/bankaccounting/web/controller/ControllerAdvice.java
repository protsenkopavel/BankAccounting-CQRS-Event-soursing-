package net.protsenko.banking.bankaccounting.web.controller;

import net.protsenko.banking.bankaccounting.domain.exception.ResourceAlreadyExistsException;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceNotFoundException;
import net.protsenko.banking.bankaccounting.web.dto.MessageDTO;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ControllerAdvice {
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public MessageDTO resourceNotFound(ResourceNotFoundException e) {
        return new MessageDTO(e.getMessage() != null ? e.getMessage() : "Not found");
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public MessageDTO resourceAlreadyExists(ResourceAlreadyExistsException e) {
        return new MessageDTO(e.getMessage() != null ? e.getMessage() : "Already exists");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public MessageDTO resourceArgumentNotValid(MethodArgumentNotValidException e) {
        Map<String, String> errors = e.getBindingResult()
                .getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        DefaultMessageSourceResolvable::getDefaultMessage,
                        (err1, err2) -> err1 +  ": " + err2
                ));

        return new MessageDTO(
                "Validation failed.",
                errors
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public MessageDTO illegalState(IllegalStateException e) {
        return new MessageDTO(e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public MessageDTO exception(Exception e) {
        e.printStackTrace();
        return new MessageDTO("Server error");
    }
}
