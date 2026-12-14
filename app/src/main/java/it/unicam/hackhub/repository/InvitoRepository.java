package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class InvitoRepository extends Repository<Invito>{

    public Set<Invito> getInvitiRicevuti(Utente utente, StatoInvito stato){
        return getStreamToSet(i -> i.getStato().equals(stato) && i.isDestinatario(utente));
    }
}

