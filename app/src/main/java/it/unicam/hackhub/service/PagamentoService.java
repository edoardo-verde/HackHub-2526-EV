package it.unicam.hackhub.service;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.model.Pagamento;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.repository.PagamentoRepository;

import java.util.Set;

public class PagamentoService implements IPagamentoService {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    public void eseguiPagamento(Pagamento pagamento) {
        pagamento.verificaDatiPagamento();
        checkSePagamentoGiaFatto(pagamento.getTeamVincitore());
        pagamentoRepository.addElement(pagamento);
    }

    public void checkSePagamentoGiaFatto(Team teamVincitore) {
        if (getPagamenti().stream().anyMatch(p -> p.getTeamVincitore().getId().equals(teamVincitore.getId())))
            throw new PagamentoFallitoException("Un pagamento per il team vincitore " + teamVincitore.getId() + " '" + teamVincitore.getNome() + "' è già stato effettuato in quest'hackathon");
    }

    public Set<Pagamento> getPagamenti() {return pagamentoRepository.getAll();}
}
