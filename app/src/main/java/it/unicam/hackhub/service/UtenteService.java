package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.persistence.UtenteRepository;

import java.util.List;

public class UtenteService implements IUtenteService{
    private final UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }

    public void registraUtente(Utente utente) throws Exception{
        if(getUtenteByEmail(utente.getEmail()) != null)
            throw new Exception("Email non disponibile.");
        if(getUtenteByUsername(utente.getUsername()) != null)
            throw new Exception("Username non disponibile.");

        utenteRepository.aggiungiUtente(utente);
    }
    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) throws Exception{
        if(vecchiaPsw.equals(utente.getPassword()))
            utente.setPassword(NuovaPsw);
        else
            throw new Exception("Password errata.");
    }

    public Utente getUtenteById(long id){
        return utenteRepository.getLista().stream()
                .filter(utente -> utente.getId() == id).findFirst().orElse(null);
    }

    public Utente getUtenteByEmail(String email){
        return utenteRepository.getLista().stream()
                .filter(utente -> utente.getEmail().equals(email)).findFirst().orElse(null);
    }

    public Utente getUtenteByUsername(String username){
        return utenteRepository.getLista().stream()
                .filter(utente -> utente.getEmail().equals(username)).findFirst().orElse(null);
    }

    public List<Utente> getUtenti(){
        return utenteRepository.getLista();
    }
}
