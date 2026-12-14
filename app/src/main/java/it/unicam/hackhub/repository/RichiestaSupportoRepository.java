package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.hackathon.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Set;

public interface RichiestaSupportoRepository extends JpaRepository<RichiestaSupporto, Long> {
    Set<RichiestaSupporto> findByHackathon(Hackathon hackathon);

    default RichiestaSupporto trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Richiesta con id: " + id + " non trovata"));
    }
}
