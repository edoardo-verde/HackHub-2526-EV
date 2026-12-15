package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Call;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA per la gestione della persistenza e delle operazioni CRUD
 * relative alle entità {@link Call}.
 */
public interface CallRepository extends JpaRepository<Call, Long> {
}

