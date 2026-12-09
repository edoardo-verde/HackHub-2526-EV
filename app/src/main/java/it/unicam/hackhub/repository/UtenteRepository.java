package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Utente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class UtenteRepository extends Repository<Utente>{
    public UtenteRepository(){super();}

    public UtenteRepository(Set<Utente> utenti){super(utenti);}

    public void save(){
        //TODO metodo per salvare lista in DB
    }

    public Optional<Utente> getUtenteByUsername(String username){
        return getAll().stream()
                .filter(u -> u.getUsername().equals(username)).findFirst();
    }

    public Optional<Utente> getUtenteByEmail(String email){
        return getAll().stream()
                .filter(utente -> utente.getEmail().equals(email)).findFirst();
    }
}
