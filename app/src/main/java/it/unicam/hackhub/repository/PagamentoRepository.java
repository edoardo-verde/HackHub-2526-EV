package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Pagamento;
import it.unicam.hackhub.model.Pagamento;
import it.unicam.hackhub.model.Team;

import java.util.Set;
import java.util.stream.Collectors;

public class PagamentoRepository extends Repository<Pagamento> {

    public PagamentoRepository() {
        super();
    }

    public PagamentoRepository(Set<Pagamento> pagamenti) {
        super(pagamenti);
    }

    public void save() {}

    public Set<Pagamento> getByTeam(Team team) {
        return getAll().stream().filter(s->s.getTeamVincitore().equals(team)).collect(Collectors.toSet());
    }

    public Set<Pagamento> getByImporto(double importo) {
        return getAll().stream().filter(s->s.getImportoVincita() == importo).collect(Collectors.toSet());
    }

    public Set<Pagamento> getByMetodoPagamento(String metodoPagamento) {
        return getAll().stream().filter(s->s.getMetodoPagamento().equals(metodoPagamento)).collect(Collectors.toSet());
    }

    public Set<Pagamento> getByCoordinata(String coordinata) {
        return getAll().stream().filter(s->s.getCoordinata().equals(coordinata)).collect(Collectors.toSet());
    }
}
