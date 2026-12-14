package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.model.Team;

import java.util.Set;
import java.util.stream.Collectors;

public class PagamentoRepository extends Repository<Pagamento> {

    public Set<Pagamento> getByHackathon(Hackathon hackathon){
        return getStreamToSet(p -> p.getHackathon().equals(hackathon));
    }
}
