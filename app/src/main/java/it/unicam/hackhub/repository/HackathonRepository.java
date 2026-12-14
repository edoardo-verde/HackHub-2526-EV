package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.Set;

public class HackathonRepository extends Repository<Hackathon>{

    public Set<Hackathon> getHackathonbyStato(StatoHackathon stato){
        return getStreamToSet(hackathon -> hackathon.getStato().getNome().equals(stato.getNome()));
    }

    public Set<Hackathon> getHackathonByStaff(Utente utente){
        return getStreamToSet(h -> h.isStaff(utente));
    }
}