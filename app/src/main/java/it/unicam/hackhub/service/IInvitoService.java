package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.util.Set;

public interface IInvitoService {
    void invita(String usernameInvitato, Utente mittente);
    void accettaInvito(Invito invito, Utente richiedente);
    void rifiutaInvito(Invito invito, Utente richiedente);
}
