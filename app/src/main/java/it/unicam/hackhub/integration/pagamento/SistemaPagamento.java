package it.unicam.hackhub.integration.pagamento;

import it.unicam.hackhub.model.pagamento.DatiPagamento;

import java.math.BigDecimal;

public interface SistemaPagamento {
    String eroga(DatiPagamento beneficiario, BigDecimal importo, String causale);
}
