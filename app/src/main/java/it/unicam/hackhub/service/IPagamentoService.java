package it.unicam.hackhub.service;

import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.model.Team;

import java.util.Set;

public interface IPagamentoService {

    void eseguiPagamento(Pagamento pagamento);
    void checkSePagamentoGiaFatto(Team teamVincitore);
    Set<Pagamento> getPagamenti();
}
