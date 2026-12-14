package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoUtenteDto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@Transactional
public class UtenteService {
    private final UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = Objects.requireNonNull(utenteRepository);
    }

    public void registraUtente(NuovoUtenteDto nuovoUtente) {
        Utente utente = new Utente(nuovoUtente.nomeCognome(), nuovoUtente.username(), nuovoUtente.mail(),
                nuovoUtente.password());
        if(utenteRepository.findByEmail(utente.getEmail()).isPresent() ||
                utenteRepository.findByUsername(utente.getUsername()).isPresent())
            throw new IllegalStateException("Email o username non disponibile.");
        utenteRepository.save(utente);
    }

    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) {
        utente.cambiaPassword(vecchiaPsw, NuovaPsw);
    }
}
