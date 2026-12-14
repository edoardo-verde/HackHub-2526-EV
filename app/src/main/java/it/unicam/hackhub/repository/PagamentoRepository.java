package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    Set<Pagamento> findByHackathon(Hackathon hackathon);
}
