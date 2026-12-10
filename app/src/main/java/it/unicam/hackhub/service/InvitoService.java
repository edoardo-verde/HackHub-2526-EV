package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.InvitoRepository;
import it.unicam.hackhub.repository.UtenteRepository;

import java.util.Set;
import java.util.stream.Collectors;

public class InvitoService implements IInvitoService{
    private final InvitoRepository invitoRepository;
    private final UtenteRepository utenteRepository;

    public InvitoService(InvitoRepository invitoRepository, UtenteRepository utenteRepository) {
        this.invitoRepository = invitoRepository;
        this.utenteRepository = utenteRepository;
    }

    public void invita(String usernameInvitato, Utente mittente){
        invitoRepository.addElement(new Invito(mittente, utenteRepository.getUtenteByUsername(usernameInvitato).get()));
        //TODO notifica a utente invitato
    };
    public void accettaInvito(Invito invito, Utente richiedente) {
        invito.accettaInvito(richiedente);
    };
    public void rifiutaInvito(Invito invito, Utente richiedente) {
        invito.rifiutaInvito(richiedente);
    };
}
