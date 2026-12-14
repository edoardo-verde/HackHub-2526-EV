package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.NoSuchElementException;

public interface InvitoRepository extends JpaRepository<Invito, Long> {
    List<Invito> findByInvitatoAndStato(Utente utente, StatoInvito stato);

    default Invito trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Invito con id: " + id + " non trovato."));
    }
}
