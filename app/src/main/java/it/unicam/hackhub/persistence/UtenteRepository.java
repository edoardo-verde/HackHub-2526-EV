package it.unicam.hackhub.persistence;

import it.unicam.hackhub.model.Utente;

import java.util.ArrayList;
import java.util.List;

public class UtenteRepository {
    private List<Utente> listaUtenti;
    public UtenteRepository()
    {
        this.listaUtenti = new ArrayList<>();
    }

    public void aggiungiUtente(Utente utente) {this.listaUtenti.add(utente);}

    public List<Utente> getLista()
    {
        return this.listaUtenti;
    }

    //TODO Metodo per caricare lista da database
}
