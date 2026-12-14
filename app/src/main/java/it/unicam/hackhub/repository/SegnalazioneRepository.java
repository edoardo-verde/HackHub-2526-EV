package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Set;

public interface SegnalazioneRepository extends JpaRepository<Segnalazione, Long> {
    Set<Segnalazione> findByHackathon(Hackathon hackathon);

    default Segnalazione trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Segnalazione con id: " + id + " non trovata."));
    }

}
