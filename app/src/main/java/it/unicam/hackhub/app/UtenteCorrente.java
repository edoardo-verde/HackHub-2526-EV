package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class UtenteCorrente {
    private final UtenteRepository utenti;

    public UtenteCorrente(UtenteRepository utenti){
        this.utenti = Objects.requireNonNull(utenti);
    }

    public Utente da(Long id){
        return utenti.trova(id);
    }
}
