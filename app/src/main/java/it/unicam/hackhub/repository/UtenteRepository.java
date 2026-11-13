package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Utente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public Optional<Utente> getUtenteByUsername(String username){
        return listaUtenti.stream()
                .filter(u -> u.getUsername().equals(username)).findFirst();
    }

    //TODO Metodo per caricare lista da database
}
