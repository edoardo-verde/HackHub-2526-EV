package it.unicam.hackhub.exceptions;

/**
 * Eccezione non controllata sollevata quando un utente tenta di eseguire un'operazione
 * per la quale non possiede i permessi o il ruolo necessario all'interno del sistema.
 */
public class AccessoNegatoException extends RuntimeException {

    /**
     * Crea una nuova istanza di {@code AccessoNegatoException} con il messaggio di dettaglio specificato.
     *
     * @param message il messaggio descrittivo che spiega il motivo del rifiuto dell'accesso
     */
    public AccessoNegatoException(String message) {
        super(message);
    }
}

