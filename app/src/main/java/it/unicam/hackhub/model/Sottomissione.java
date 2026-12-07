package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class Sottomissione extends Entita{
    private String nome;
    private Team team;
    private Hackathon hackathon;
    private LocalDate dataSottomissione;
    private Valutazione valutazione;

    public Sottomissione(String nome, Team team) {
        this.nome = nome;
        this.team = team;
        this.hackathon = team.getHackatonInCorso();
        this.dataSottomissione = LocalDate.now();
        this.valutazione = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Team getTeam() {
        return team;
    }

    public Hackathon getHackathon() {
        return hackathon;
    }

    public LocalDate getDataSottomissione() {
        return dataSottomissione;
    }

    public Valutazione getValutazione() {
        return valutazione;
    }

    public void setValutazione(Valutazione valutazione, Utente richiedente){
        if(!hackathon.getGiudice().equals(richiedente))
            throw new AccessoNegatoException("Solo il giudice può valutare una sottomissione.");
        this.valutazione = valutazione;
    }

    public boolean valutata(){
        return valutazione != null;
    }
}