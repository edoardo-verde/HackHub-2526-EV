package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface UtenteRepository extends JpaRepository<Utente, Long> {
    Optional<Utente> findByUsername(String username);
    Optional<Utente> findByEmail(String email);

    default Utente trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Utente con id: " + id + " non trovato."));
    }
}
