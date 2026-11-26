package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.InvitoRepository;

import java.util.Set;
import java.util.stream.Collectors;

public class InvitoService implements IInvitoService{
    private final InvitoRepository invitoRepository;

    public InvitoService(InvitoRepository invitoRepository) {
        this.invitoRepository = invitoRepository;
    }

    public void invita(Invito invito){
        invitoRepository.addElement(invito);
        //TODO notifica a utente invitato
    };
    public void accettaInvito(Invito invito, Utente richiedente) {
        invito.accettaInvito(richiedente);
    };
    public void rifiutaInvito(Invito invito, Utente richiedente) {
        invito.rifiutaInvito(richiedente);
    };

    public Set<Invito> getListaInvito(Utente utente){return invitoRepository.getInvitiByUtente(utente);};
    public Set<Invito> getInvitiByStato(StatoInvito stato) {return invitoRepository.getInvitiByState(stato);}
    public Set<Invito> getInvitiRicevuti(Utente utente, StatoInvito stato){
        return invitoRepository.getInvitiRicevuti(utente, stato);}
}
