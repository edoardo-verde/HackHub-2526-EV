package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Team}.
 */
public interface TeamRepository extends JpaRepository<Team, Long> {

    /**
     * Cerca un team tramite il suo nome univoco.
     *
     * @param nome il nome del team da cercare
     * @return un {@link Optional} contenente il {@link Team} se trovato, altrimenti vuoto
     */
    Optional<Team> findByNome(String nome);

    /**
     * Cerca un team tramite il suo identificativo univoco, sollevando un'eccezione
     * qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco del team
     * @return l'istanza di {@link Team} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcun team con l'ID specificato
     */
    default Team trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Team con id: " + id + " non trovato."));
    }
}

