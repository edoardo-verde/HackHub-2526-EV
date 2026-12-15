package it.unicam.hackhub.exceptions;

/**
 * Eccezione non controllata sollevata quando un'operazione richiede un utente autenticato
 * ma la sessione o le credenziali risultano assenti o non valide.
 */
public class NonAutenticatoException extends RuntimeException {

    /**
     * Crea una nuova istanza di {@code NonAutenticatoException} con il messaggio di dettaglio specificato.
     *
     * @param message il messaggio descrittivo che spiega il motivo del fallimento dell'autenticazione
     */
    public NonAutenticatoException(String message) {
        super(message);
    }
}

