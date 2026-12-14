package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Call;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallRepository extends JpaRepository<Call, Long> {
}
