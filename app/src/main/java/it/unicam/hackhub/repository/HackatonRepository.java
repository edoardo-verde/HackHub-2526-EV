package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class HackatonRepository extends Repository<Hackathon>{

    public HackatonRepository() {super();}

    public HackatonRepository(Set<Hackathon> hackathons){
        super(hackathons);
    }

    public void save(){
        //TODO motodo per salvare lista in DB
    }

    public Set<Hackathon> getHackathonbyStato(StatoHackathon stato){
        return getAll().stream()
                .filter(hackathon -> hackathon.getStato().equals(stato)).collect(Collectors.toSet());
    }

    public Set<Hackathon> getHackathonByStaff(Utente utente){
        return getAll().stream().filter(h -> h.getMentori().contains(utente) ||
                h.getGiudice().equals(utente) || h.getOrganizzatore().equals(utente)).collect(Collectors.toSet());
    }
}