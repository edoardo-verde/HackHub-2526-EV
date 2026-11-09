package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;

import java.util.List;

public interface IInvitoService {
    void invita(Invito invito);
    void accettaInvito(Invito invito) throws Exception;
    void rifiutaInvito(Invito invito) throws Exception;

    List<Invito> getListaInvito(Utente utente);
}
