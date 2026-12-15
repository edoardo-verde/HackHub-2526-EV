package it.unicam.hackhub.model.pagamento;

/**
 * Enumerazione degli stati possibili del ciclo di vita di un {@link Pagamento}.
 */
public enum StatoPagamento {
    /**
     * Il pagamento è stato registrato ma non ancora processato.
     */
    DA_EROGARE,

    /**
     * Il pagamento è stato completato con successo.
     */
    EROGATO,

    /**
     * Il tentativo di erogazione del pagamento non è andato a buon fine.
     */
    FALLITO
}

