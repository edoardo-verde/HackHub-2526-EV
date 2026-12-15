package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovoUtenteDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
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

    public Utente registraUtente(NuovoUtenteDto nuovoUtente) {
        Utente utente = new Utente(nuovoUtente.nomeCognome(), nuovoUtente.username(), nuovoUtente.mail(),
                nuovoUtente.password());
        if(utenteRepository.findByEmail(utente.getEmail()).isPresent() ||
                utenteRepository.findByUsername(utente.getUsername()).isPresent())
            throw new IllegalStateException("Email o username non disponibile.");
        utenteRepository.save(utente);
        return utente;
    }

    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) {
        utente.cambiaPassword(vecchiaPsw, NuovaPsw);
    }

    @Transactional(readOnly = true)
    public Utente login(String username, String password){
        Utente utente = utenteRepository.findByUsername(username)
                .orElseThrow(() -> new AccessoNegatoException("Credenziali non valide."));
        if (!utente.verificaPassword(password))
            throw new AccessoNegatoException("Credenziali non valide.");
        return utente;
    }
}
