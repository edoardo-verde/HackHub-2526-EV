package it.unicam.hackhub.integration.pagamento;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.model.pagamento.DatiPagamento;

import java.math.BigDecimal;

/**
 * Interfaccia che definisce il contratto per i servizi esterni di pagamento
 * incaricati dell'erogazione dei premi in denaro ai beneficiari.
 */
public interface SistemaPagamento {

    /**
     * Eroga un trasferimento monetario verso il beneficiario indicato.
     *
     * @param beneficiario i {@link DatiPagamento} del destinatario (metodo e coordinata)
     * @param importo      l'importo monetario da accreditare
     * @param causale      la causale o descrizione associata al pagamento
     * @return l'identificativo univoco della transazione effettuata
     * @throws PagamentoFallitoException se l'operazione di pagamento non va a buon fine
     */
    String eroga(DatiPagamento beneficiario, BigDecimal importo, String causale);
}

