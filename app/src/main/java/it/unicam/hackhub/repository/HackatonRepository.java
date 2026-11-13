package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HackatonRepository {
    private List<Hackathon> listaHackathon;
    public HackatonRepository()
    {
        this.listaHackathon = new ArrayList<>();
    }

    public void save(){
        //TODO motodo per salvare lista in DB
    }

    public void aggiungiHackathon(Hackathon hackathon)
    {
        this.listaHackathon.add(hackathon);
    }

    public List<Hackathon> getHackathon()
    {
        return this.listaHackathon;
    }

    public List<Hackathon> getHackathonbyStato(StatoHackathon stato){
        return listaHackathon.stream().filter(hackathon -> hackathon.getStato().equals(stato)).toList();
    }

    public Optional<Hackathon> getHackathonById(long id){
        return listaHackathon.stream().filter(hackathon -> hackathon.getIdHackathon() == id).findFirst();
    }
}