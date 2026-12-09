package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoUtenteDto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;

import java.util.Set;

public class UtenteService implements IUtenteService{
    private final UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }

    public void registraUtente(NuovoUtenteDto nuovoUtente) {
        Utente utente = new Utente(nuovoUtente.nomeCognome(), nuovoUtente.username(), nuovoUtente.mail(),
                nuovoUtente.password());
        if(utenteRepository.getUtenteByEmail(utente.getEmail()).isPresent() ||
                utenteRepository.getUtenteByUsername(utente.getUsername()).isPresent())
            throw new IllegalArgumentException("Email o username non disponibile.");
        utenteRepository.addElement(utente);
    }
    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) {
        if(!vecchiaPsw.equals(utente.getPassword()))
            throw new IllegalArgumentException("Password errata.");
        utente.setPassword(NuovaPsw);
    }
}
