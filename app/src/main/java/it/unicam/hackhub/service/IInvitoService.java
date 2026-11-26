package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.util.Set;

public interface IInvitoService {
    void invita(Invito invito);
    void accettaInvito(Invito invito, Utente richiedente);
    void rifiutaInvito(Invito invito, Utente richiedente);

    Set<Invito> getListaInvito(Utente utente);
    Set<Invito> getInvitiByStato(StatoInvito stato);
    Set<Invito> getInvitiRicevuti(Utente utente, StatoInvito stato);
}
