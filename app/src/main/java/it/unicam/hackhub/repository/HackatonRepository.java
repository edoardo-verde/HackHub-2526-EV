package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HackatonRepository extends Repository<Hackathon>{

    public HackatonRepository() {super();}

    public HackatonRepository(List<Hackathon> hackathons){
        super(hackathons);
    }

    public void save(){
        //TODO motodo per salvare lista in DB
    }

    public List<Hackathon> getHackathonbyStato(StatoHackathon stato){
        return getAll().stream().filter(hackathon -> hackathon.getStato().equals(stato)).toList();
    }
}