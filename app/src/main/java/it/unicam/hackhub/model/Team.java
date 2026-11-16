package it.unicam.hackhub.model;

import java.util.ArrayList;
import java.util.List;

public class Team extends Entita{
    private String nome;
    private List<Utente> componenti;
    private Hackathon hackatonInCorso;

    public Team(String nome){
        this.nome = nome;
        this.componenti = new ArrayList<>();
    }

    public Team(String nome, List<Utente> componenti){
        this.nome = nome;
        this.componenti = componenti;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Utente> getComponenti(){
        return this.componenti;
    }

    public void aggiungiUtente(Utente utente){
        componenti.add(utente);
    }

    public void eliminaUtente(Utente utente){
        componenti.remove(utente);
    }

    public Hackathon getHackatonInCorso(){
        return this.hackatonInCorso;
    }

    public boolean teamImpegnato(){
        return hackatonInCorso != null;
    }

}
