package it.unicam.hackhub.model;

import java.util.ArrayList;
import java.util.List;

public class ListaHackathon {
    private List<Hackathon> listahackathon;
    public ListaHackathon()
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
}
