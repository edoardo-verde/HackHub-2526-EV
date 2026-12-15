package it.unicam.hackhub.exceptions;

/**
 * Eccezione non controllata sollevata quando l'elaborazione o l'erogazione
 * di un pagamento tramite il servizio esterno non va a buon fine.
 */
public class PagamentoFallitoException extends RuntimeException {

    /**
     * Crea una nuova istanza di {@code PagamentoFallitoException} con il messaggio di dettaglio specificato.
     *
     * @param message il messaggio descrittivo che indica la causa del fallimento del pagamento
     */
    public PagamentoFallitoException(String message) {
        super(message);
    }
}


