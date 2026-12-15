package it.unicam.hackhub.controller;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.NonAutenticatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GestoreEccezioni {
    private static final Logger log = LoggerFactory.getLogger(GestoreEccezioni.class);

    public record Errore(int stato, String messaggio) { }

    //errori segnalati dal dominio

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Errore> nonTrovato(NoSuchElementException e) {
        return risposta(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(NonAutenticatoException.class)
    public ResponseEntity<Errore> nonAutenticato(NonAutenticatoException e) {
        return risposta(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(AccessoNegatoException.class)
    public ResponseEntity<Errore> accessoNegato(AccessoNegatoException e) {
        return risposta(HttpStatus.FORBIDDEN, e.getMessage());
    }

    @ExceptionHandler(OperazioneNonConsentitaException.class)
    public ResponseEntity<Errore> conflitto(OperazioneNonConsentitaException e) {
        return risposta(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Errore> datiNonValidi(IllegalArgumentException e) {
        return risposta(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    //errori nella forma della richiesta

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Errore> validazione(MethodArgumentNotValidException e) {
        String messaggio = e.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return risposta(HttpStatus.BAD_REQUEST, messaggio);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Errore> corpoNonLeggibile(HttpMessageNotReadableException e) {
        return risposta(HttpStatus.BAD_REQUEST, "Il corpo della richiesta non è un JSON valido.");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Errore> tipoErrato(MethodArgumentTypeMismatchException e) {
        return risposta(HttpStatus.BAD_REQUEST, "Valore non valido per il parametro '" + e.getName() + "'.");
    }

    //tutto il resto

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Errore> altro(Exception e) {
        if (e instanceof ErrorResponse errore) {
            HttpStatusCode stato = errore.getStatusCode();
            return ResponseEntity.status(stato).body(new Errore(stato.value(), errore.getBody().getDetail()));
        }
        log.error("Errore non gestito", e);
        return risposta(HttpStatus.INTERNAL_SERVER_ERROR, "Errore interno del server.");
    }

    private ResponseEntity<Errore> risposta(HttpStatus stato, String messaggio) {
        return ResponseEntity.status(stato).body(new Errore(stato.value(), messaggio));
    }
}
