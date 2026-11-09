package it.unicam.hackhub.persistence;

import it.unicam.hackhub.model.Hackathon;

import java.util.ArrayList;
import java.util.List;

public class HackatonRepository {
    private List<Hackathon> listahackathon;
    public HackatonRepository()
    {
        this.listahackathon = new ArrayList<>();
    }

    public void aggiungiHackathon(Hackathon hackathon)
    {
        this.listahackathon.add(hackathon);
    }

    public List<Hackathon> getLista()
    {
        return this.listahackathon;
    }

    //TODO Metodo per caricare lista da database
}