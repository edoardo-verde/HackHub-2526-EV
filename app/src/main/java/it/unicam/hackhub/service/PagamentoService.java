package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Pagamento;
import it.unicam.hackhub.repository.PagamentoRepository;

import java.util.Set;

//TODO import servizio
public class PagamentoService /*implements IPagamentoService*/ {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    public void eseguiPagamento(Pagamento pagamento) {
        pagamento.verificaDatiPagamento();
        pagamentoRepository.addElement(pagamento);
    }

    /*public void checkSePagamentoGiaFatto() {
        if(pagamentoRepository.getAll().stream()
                .filter(pagamento -> pagamento.getTeamVincitore().findFirst()) )
            return;
    }*/

    public Set<Pagamento> getPagamenti() {return pagamentoRepository.getAll();}
}
