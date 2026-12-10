package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class Sottomissione extends Entita{
    private String nome;
    private Team team;
    private LocalDate dataSottomissione;
    private String link;
    private Valutazione valutazione;

    public Sottomissione(String nome, Team team, String link) {
        this.nome = nome;
        this.team = team;
        this.dataSottomissione = LocalDate.now();
        this.link = link;
        this.valutazione = null;
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public Team getTeam() {
        return team;
    }

    public LocalDate getDataSottomissione() {
        return dataSottomissione;
    }

    public String getLink(){
        return link;
    }

    private void setLink(String link){
        this.link = link;
    }

    public void aggiorna(String nome, String link, Utente richiedente){
        if(!team.getComponenti().contains(richiedente))
            throw new AccessoNegatoException("Solo un componente del team può aggiornare una sottomissione.");
        setNome(nome);
        setLink(link);
    }

    public Valutazione getValutazione() {
        return valutazione;
    }

    public void setValutazione(Valutazione valutazione, Utente richiedente){
        if(!team.getHackatonInCorso().getGiudice().equals(richiedente))
            throw new AccessoNegatoException("Solo il giudice può valutare una sottomissione.");
        this.valutazione = valutazione;
    }

    public boolean valutata(){
        return valutazione != null;
    }
}