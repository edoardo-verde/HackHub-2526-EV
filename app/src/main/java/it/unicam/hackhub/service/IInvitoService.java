package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;

import java.util.Set;

public interface IInvitoService {
    void invita(Invito invito);
    void accettaInvito(Invito invito, Utente richiedente);
    void rifiutaInvito(Invito invito, Utente richiedente);

    Set<Invito> getListaInvito(Utente utente);
}
