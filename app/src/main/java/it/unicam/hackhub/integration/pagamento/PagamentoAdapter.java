package it.unicam.hackhub.integration.pagamento;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.model.pagamento.DatiPagamento;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Adattatore che implementa {@link SistemaPagamento} delegando l'esecuzione
 * dei trasferimenti monetari al servizio esterno {@link PagamentoEsternoApi}.
 * Converte i dati di pagamento e l'importo del dominio nei parametri richiesti
 * dall'API esterna (canale e centesimi) e traduce eventuali errori in
 * {@link PagamentoFallitoException}.
 */
public class PagamentoAdapter implements SistemaPagamento{
    private final PagamentoEsternoApi api;

    /**
     * Crea un nuovo adattatore associandolo all'implementazione dell'API esterna dei pagamenti.
     *
     * @param api il client {@link PagamentoEsternoApi} da utilizzare (non può essere {@code null})
     * @throws NullPointerException se {@code api} è {@code null}
     */
    public PagamentoAdapter(PagamentoEsternoApi api){
        this.api = Objects.requireNonNull(api);
    }

    /**
     * Eroga un pagamento verso il beneficiario convertendo il metodo di pagamento
     * nel canale esterno corrispondente e l'importo in centesimi.
     *
     * @param beneficiario i {@link DatiPagamento} del destinatario (metodo e coordinata)
     * @param importo      l'importo monetario da trasferire
     * @param causale      la descrizione o causale dell'operazione di pagamento
     * @return l'identificativo univoco della transazione restituito dal servizio esterno
     * @throws PagamentoFallitoException se l'API esterna rifiuta l'operazione o solleva un errore
     * @throws ArithmeticException       se l'importo contiene più di due cifre decimali
     */
    @Override
    public String eroga(DatiPagamento beneficiario, BigDecimal importo, String causale) {
        String canale = switch (beneficiario.metodo()) {
            case PAYPAL -> "PAYPAL";
            case BONIFICO -> "SEPA";
        };
        long centesimi = importo.movePointRight(2).longValueExact();
        try {
            return api.transfer(canale, beneficiario.coordinata(), centesimi, causale);
        } catch (RuntimeException e) {
            throw new PagamentoFallitoException("Pagamento rifiutato: " + e.getMessage());
        }
    }
}

