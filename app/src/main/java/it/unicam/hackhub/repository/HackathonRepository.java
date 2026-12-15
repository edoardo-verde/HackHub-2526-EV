package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Hackathon}.
 */
public interface HackathonRepository extends JpaRepository<Hackathon, Long> {

    /**
     * Recupera tutti gli hackathon che si trovano nello stato specificato.
     *
     * @param stato lo {@link StatoHackathon} su cui filtrare i risultati
     * @return la lista degli {@link Hackathon} nello stato richiesto
     */
    List<Hackathon> findByStato(StatoHackathon stato);

    /**
     * Recupera tutti gli hackathon in cui l'utente indicato ricopre un ruolo nello staff
     * (come organizzatore, giudice o mentore).
     *
     * @param utente l'{@link Utente} di cui cercare gli hackathon gestiti
     * @return la lista distinta degli {@link Hackathon} associati allo staff dell'utente
     */
    @Query("""
           select distinct h from Hackathon h left join h.mentori m
           where h.organizzatore = :utente or h.giudice = :utente or m = :utente
           """)
    List<Hackathon> findByStaff(Utente utente);

    /**
     * Cerca un hackathon tramite il suo identificativo univoco, sollevando un'eccezione
     * qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco dell'hackathon
     * @return l'istanza di {@link Hackathon} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcun hackathon con l'ID specificato
     */
    default Hackathon trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Hackathon con id: " + id + " non trovato"));
    }
}
