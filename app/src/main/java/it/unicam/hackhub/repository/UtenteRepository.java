package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Utente;

import java.util.*;

public class UtenteRepository extends Repository<Utente>{

    public Optional<Utente> getUtenteByUsername(String username){
        return getAll().stream()
                .filter(u -> u.getUsername().equals(username)).findFirst();
    }

    public Optional<Utente> getUtenteByEmail(String email){
        return getAll().stream()
                .filter(utente -> utente.getEmail().equals(email)).findFirst();
    }
}
