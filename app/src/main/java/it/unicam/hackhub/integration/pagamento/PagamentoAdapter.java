package it.unicam.hackhub.integration.pagamento;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.model.pagamento.DatiPagamento;

import java.util.Objects;

public class PagamentoAdapter implements SistemaPagamento{
    private final PagamentoEsternoApi api;

    public PagamentoAdapter(PagamentoEsternoApi api){
        this.api = Objects.requireNonNull(api);
    }

    @Override
    public String eroga(DatiPagamento beneficiario, double importo, String causale) {
        String canale = switch (beneficiario.metodo()) {
            case PAYPAL -> "PAYPAL";
            case BONIFICO -> "SEPA";
        };
        long centesimi = Math.round(importo * 100);
        try {
            return api.transfer(canale, beneficiario.coordinata(), centesimi, causale);
        } catch (RuntimeException e) {
            throw new PagamentoFallitoException("Pagamento rifiutato: " + e.getMessage());
        }
    }
}
