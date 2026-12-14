package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByNome(String nome);

    default Team trova(Long id){
        return findById(id).orElseThrow(() -> new NoSuchElementException("Team con id: " + id + " non trovato."));
    }
}
