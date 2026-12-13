package it.unicam.hackhub.integration.pagamento;

import java.util.UUID;

public class PagamentoEsternoApi {
    private static final long LIMITE_CENTESIMI = 100_000_000L;

    public String transfer(String channel, String beneficiary, long amountCents, String reference){
        if(!channel.equals("PAYPAL") && !channel.equals("SEPA"))
            throw new IllegalArgumentException("Il canale " + channel + " non è supportato.");
        if(amountCents < 0 || amountCents > LIMITE_CENTESIMI)
            throw new IllegalArgumentException("Importo rifiutato dal circuito");
        return "TX-" + UUID.randomUUID();
    }
}
