package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.hackathon.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Set;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link RichiestaSupporto}.
 */
public interface RichiestaSupportoRepository extends JpaRepository<RichiestaSupporto, Long> {

    /**
     * Recupera tutte le richieste di supporto inviate nell'ambito di uno specifico hackathon.
     *
     * @param hackathon l'{@link Hackathon} di cui recuperare le richieste di supporto
     * @return l'insieme delle {@link RichiestaSupporto} associate all'hackathon indicato
     */
    Set<RichiestaSupporto> findByHackathon(Hackathon hackathon);

    /**
     * Cerca una richiesta di supporto tramite il suo identificativo univoco, sollevando
     * un'eccezione qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco della richiesta di supporto
     * @return l'istanza di {@link RichiestaSupporto} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcuna richiesta di supporto con l'ID specificato
     */
    default RichiestaSupporto trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Richiesta con id: " + id + " non trovata"));
    }
}

