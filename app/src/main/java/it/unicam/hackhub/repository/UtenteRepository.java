package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Utente}.
 */
public interface UtenteRepository extends JpaRepository<Utente, Long> {

    /**
     * Cerca un utente tramite il suo username univoco.
     *
     * @param username lo username dell'utente da cercare
     * @return un {@link Optional} contenente l'{@link Utente} se trovato, altrimenti vuoto
     */
    Optional<Utente> findByUsername(String username);

    /**
     * Cerca un utente tramite il suo indirizzo email univoco.
     *
     * @param email l'email dell'utente da cercare
     * @return un {@link Optional} contenente l'{@link Utente} se trovato, altrimenti vuoto
     */
    Optional<Utente> findByEmail(String email);

    /**
     * Cerca un utente tramite il suo identificativo univoco, sollevando un'eccezione
     * qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco dell'utente
     * @return l'istanza di {@link Utente} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcun utente con l'ID specificato
     */
    default Utente trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Utente con id: " + id + " non trovato."));
    }
}

