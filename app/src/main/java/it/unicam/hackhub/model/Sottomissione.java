package it.unicam.hackhub.model;

import java.time.LocalDate;

public class Sottomissione {

    private long id;
    private String nome;
    private Team team;
    private Hackathon hackathon;
    private LocalDate dataSottomissione;
    private int punteggio;

    public Sottomissione(String nome, Team team) {
        //TODO metodo per generare id
        this.nome = nome;
        this.team = team;
        this.hackathon = team.getHackatonInCorso();
        this.dataSottomissione = LocalDate.now();
        this.punteggio = 0;
    }

    public long getId() {
        return id;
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

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio){
        this.punteggio = punteggio;
    }
}
