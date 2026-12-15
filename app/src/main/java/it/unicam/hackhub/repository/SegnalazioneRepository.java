package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Set;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Segnalazione}.
 */
public interface SegnalazioneRepository extends JpaRepository<Segnalazione, Long> {

    /**
     * Recupera tutte le segnalazioni effettuate nell'ambito di uno specifico hackathon.
     *
     * @param hackathon l'{@link Hackathon} di cui recuperare le segnalazioni
     * @return l'insieme delle {@link Segnalazione} associate all'hackathon indicato
     */
    Set<Segnalazione> findByHackathon(Hackathon hackathon);

    /**
     * Cerca una segnalazione tramite il suo identificativo univoco, sollevando
     * un'eccezione qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco della segnalazione
     * @return l'istanza di {@link Segnalazione} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcuna segnalazione con l'ID specificato
     */
    default Segnalazione trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Segnalazione con id: " + id + " non trovata."));
    }

}
