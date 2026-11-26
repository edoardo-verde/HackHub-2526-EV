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
    public InvitoRepository(){super();}

    public InvitoRepository(Set<Invito> inviti){super(inviti);}

    public void save() {
        //TODO metodo per salvare lista in DB
    }

    public Set<Invito> getInvitiByState(StatoInvito stato){
        return getStreamToSet(i -> i.getStato().equals(stato));
    }

    public Set<Invito> getInvitiByUtente(Utente utente){
        return getStreamToSet(i -> i.getInvitato().equals(utente));
    }

    public Set<Invito> getInvitiByTeam(Team team){
        return getStreamToSet(i -> i.getTeam().equals(team));
    }

    public Set<Invito> getInvitiRicevuti(Utente utente, StatoInvito stato){
        return getStreamToSet(i -> i.getStato().equals(stato) && i.isDestinatario(utente));
    }
}

