package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.NoSuchElementException;

public interface HackathonRepository extends JpaRepository<Hackathon, Long> {
    List<Hackathon> findByStato(StatoHackathon stato);

    @Query("""
           select distinct h from Hackathon h left join h.mentori m
           where h.organizzatore = :utente or h.giudice = :utente or m = :utente
           """)
    List<Hackathon> findByStaff(Utente utente);

    default Hackathon trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Hackathon con id: " + id + " non trovato"));
    }
}