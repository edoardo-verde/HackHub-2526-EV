package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Pagamento}.
 */
public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    /**
     * Recupera tutti i pagamenti associati a uno specifico hackathon.
     *
     * @param hackathon l'{@link Hackathon} di cui cercare i pagamenti
     * @return l'insieme dei {@link Pagamento} collegati all'hackathon indicato
     */
    Set<Pagamento> findByHackathon(Hackathon hackathon);
}

