package it.unicam.hackhub.app;

import it.unicam.hackhub.exceptions.NonAutenticatoException;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Objects;

@Component
@SessionScope
public class UtenteCorrente {
    private final UtenteRepository utenti;
    private Long idUtente;

    public UtenteCorrente(UtenteRepository utenti){
        this.utenti = Objects.requireNonNull(utenti);
    }

    public void accedi(Utente utente){
        this.idUtente = utente.getId();
    }

    public void esci(){
        this.idUtente = null;
    }

    public Utente get(){
        if(idUtente == null)
            throw new NonAutenticatoException("Devi effettuare l'accesso");
        return utenti.trova(idUtente);
    }
}
