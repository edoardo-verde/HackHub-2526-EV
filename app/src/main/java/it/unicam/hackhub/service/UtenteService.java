package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;

import java.util.Set;

public class UtenteService implements IUtenteService{
    private final UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }

    public void registraUtente(Utente utente) {
        if(getUtenteByEmail(utente.getEmail()) != null || getUtenteByUsername(utente.getUsername()) != null)
            throw new IllegalArgumentException("Email non disponibile.");
        utenteRepository.addElement(utente);
    }
    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) {
        if(!vecchiaPsw.equals(utente.getPassword()))
            throw new IllegalArgumentException("Password errata.");
        utente.setPassword(NuovaPsw);
    }

    public Utente getUtenteById(long id) {
        return utenteRepository.getById(id);
    }

    public Utente getUtenteByEmail(String email){
        return utenteRepository.getAll().stream()
                .filter(utente -> utente.getEmail().equals(email)).findFirst().orElse(null);
    }

    public Utente getUtenteByUsername(String username){
        return utenteRepository.getAll().stream()
                .filter(utente -> utente.getUsername().equals(username)).findFirst().orElse(null);
    }

    public Set<Utente> getUtenti(){
        return utenteRepository.getAll();
    }
}
