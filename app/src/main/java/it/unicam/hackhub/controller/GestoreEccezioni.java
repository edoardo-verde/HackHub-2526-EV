package it.unicam.hackhub.controller;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.NonAutenticatoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GestoreEccezioni {
    public record Errore(int stato, String messaggio){}

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Errore> nonTrovato(NoSuchElementException e){
        return risposta(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(AccessoNegatoException.class)
    public ResponseEntity<Errore> accessoNegato(AccessoNegatoException e){
        return risposta(HttpStatus.FORBIDDEN, e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Errore> conflitto(IllegalStateException e){
        return risposta(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Errore> datiNonValidi(IllegalArgumentException e){
        return risposta(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(NonAutenticatoException.class)
    public ResponseEntity<Errore> nonAutenticato(NonAutenticatoException e){
        return risposta(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Errore> validazione(MethodArgumentNotValidException e){
        String messaggio = e.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return risposta(HttpStatus.BAD_REQUEST, messaggio);
    }

    private ResponseEntity<Errore> risposta(HttpStatus stato, String messaggio) {
        return ResponseEntity.status(stato).body(new Errore(stato.value(), messaggio));
    }
}
