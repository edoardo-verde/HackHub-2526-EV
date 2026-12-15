package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle query
 * relative alle entità {@link Invito}.
 */
public interface InvitoRepository extends JpaRepository<Invito, Long> {

    /**
     * Recupera tutti gli inviti destinati a un determinato utente che si trovano nello stato indicato.
     *
     * @param utente l'{@link Utente} destinatario degli inviti
     * @param stato  lo {@link StatoInvito} su cui filtrare i risultati (es. {@link StatoInvito#PENDENTE})
     * @return la lista degli {@link Invito} corrispondenti ai criteri
     */
    List<Invito> findByInvitatoAndStato(Utente utente, StatoInvito stato);

    /**
     * Cerca un invito tramite il suo identificativo univoco, sollevando un'eccezione
     * qualora non sia presente nel database.
     *
     * @param id l'identificativo univoco dell'invito
     * @return l'istanza di {@link Invito} corrispondente all'ID
     * @throws NoSuchElementException se non esiste alcun invito con l'ID specificato
     */
    default Invito trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Invito con id: " + id + " non trovato."));
    }
}

