package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class InvitoRepository extends Repository<Invito>{
    public InvitoRepository(){super();}

    public InvitoRepository(Set<Invito> inviti){super(inviti);}

    public void save() {
        //TODO metodo per salvare lista in DB
    }

    public Set<Invito> getInvitiByState(StatoInvito stato){
        return getAll().stream()
                .filter(i -> i.getStato().equals(stato)).collect(Collectors.toSet());
    }

    public Set<Invito> getInvitiByUtente(Utente utente){
        return getAll().stream()
                .filter(i -> i.getInvitato().equals(utente)).collect(Collectors.toSet());
    }
}

