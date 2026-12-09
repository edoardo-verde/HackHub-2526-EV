package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoUtenteDto;
import it.unicam.hackhub.model.Utente;

import java.util.Set;

public interface IUtenteService {
    void registraUtente(NuovoUtenteDto nuovoUtente);
    void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw);

}
