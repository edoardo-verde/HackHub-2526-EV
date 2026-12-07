package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.Set;

public class HackatonRepository extends Repository<Hackathon>{

    public HackatonRepository() {super();}

    public HackatonRepository(Set<Hackathon> hackathons){
        super(hackathons);
    }

    public void save(){
        //TODO motodo per salvare lista in DB
    }

    public Set<Hackathon> getHackathonbyStato(StatoHackathon stato){
        return getStreamToSet(hackathon -> hackathon.getStato().getNome().equals(stato.getNome()));
    }

    public Set<Hackathon> getHackathonByStaff(Utente utente){
        return getStreamToSet(h -> h.getMentori().contains(utente) ||
                h.getGiudice().equals(utente) || h.getOrganizzatore().equals(utente));
    }
}