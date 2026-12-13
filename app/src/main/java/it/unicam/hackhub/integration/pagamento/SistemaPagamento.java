package it.unicam.hackhub.integration.pagamento;

import it.unicam.hackhub.model.pagamento.DatiPagamento;

public interface SistemaPagamento {
    String eroga(DatiPagamento beneficiario, double importo, String causale);
}
