package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Utente;

import java.util.Set;

public interface IUtenteService {
    void registraUtente(Utente utente) throws Exception;
    void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) throws Exception;

    Utente getUtenteById(long id) throws Exception;
    Utente getUtenteByEmail(String email);
    Utente getUtenteByUsername(String username);
    Set<Utente> getUtenti();
}
