package it.unicam.hackhub.model;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.HashSet;
import java.util.Set;

public class Team extends Entita{
    private String nome;
    private Set<Utente> componenti;
    private Hackathon hackatonInCorso;

    public Team(String nome){
        this.nome = nome;
        this.componenti = new HashSet<>();
    }

    public Team(String nome, Set<Utente> componenti){
        this.nome = nome;
        this.componenti = componenti;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Utente> getComponenti(){
        return this.componenti;
    }

    public void aggiungiUtente(Utente utente){
        if(hackatonInCorso.getStato() != StatoHackathon.ISCRIZIONE || componenti.size() >= hackatonInCorso.getDimensioneMaxTeam())
            throw new IllegalStateException("Impossibile aggiungere utente.");
        componenti.add(utente);
    }

    public void eliminaUtente(Utente utente){
        componenti.remove(utente);
    }

    public Hackathon getHackatonInCorso(){
        return this.hackatonInCorso;
    }

    public void setHackatonInCorso(Hackathon hackathon){this.hackatonInCorso = hackathon;}

    public boolean teamImpegnato(){
        return hackatonInCorso != null;
    }

}
