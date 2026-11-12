package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.InvitoRepository;

import java.util.List;
import java.util.stream.Collectors;

public class InvitoService implements IInvitoService{
    private final InvitoRepository invitoRepository;

    public InvitoService(InvitoRepository invitoRepository) {
        this.invitoRepository = invitoRepository;
    }

    public void invita(Invito invito){
        invitoRepository.aggiungiInvito(invito);
        //TODO notifica a utente invitato
    };
    public void accettaInvito(Invito invito) throws Exception {
        invito.rispondiInvito(StatoInvito.ACCETTATO);
    };
    public void rifiutaInvito(Invito invito) throws Exception {
        invito.rispondiInvito(StatoInvito.RIFIUTATO);
    };

    public List<Invito> getListaInvito(Utente utente){
        return invitoRepository.getInviti().stream()
                .filter(invito -> invito.getInvitato().equals(utente)).collect(Collectors.toList());
    };
}
