package it.unicam.hackhub.integration.pagamento;

import java.util.UUID;

/**
 * Simulazione o client dell'API esterna per l'esecuzione dei trasferimenti monetari.
 * Valida il canale di pagamento supportato e l'importo massimo consentito prima di generare
 * un identificativo univoco di transazione.
 */
public class PagamentoEsternoApi {
    private static final long LIMITE_CENTESIMI = 100_000_000L;

    /**
     * Esegue un trasferimento di denaro verso il beneficiario indicato tramite il canale specificato.
     *
     * @param channel     il canale di pagamento richiesto (valori supportati: {@code PAYPAL}, {@code SEPA})
     * @param beneficiary la coordinata o identificativo del beneficiario
     * @param amountCents l'importo da trasferire espresso in centesimi (compreso tra 0 e {@code 100_000_000})
     * @param reference   la causale o riferimento dell'operazione
     * @return il codice identificativo della transazione generato nel formato {@code TX-<UUID>}
     * @throws IllegalArgumentException se il canale non è supportato oppure se l'importo è negativo
     *                                  o supera il limite massimo consentito
     */
    public String transfer(String channel, String beneficiary, long amountCents, String reference){
        if(!channel.equals("PAYPAL") && !channel.equals("SEPA"))
            throw new IllegalArgumentException("Il canale " + channel + " non è supportato.");
        if(amountCents < 0 || amountCents > LIMITE_CENTESIMI)
            throw new IllegalArgumentException("Importo rifiutato dal circuito");
        return "TX-" + UUID.randomUUID();
    }
}

