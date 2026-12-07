package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;

public abstract class StatoHackathon {
    private final String nome;

    public StatoHackathon(String nome){
        this.nome = nome;
    }

    public void iscriviTeam(Hackathon hackathon, Team team, Utente richiedente){
        nonConsentito("iscrivere un team");
    }

    public void caricaSottomissione(Hackathon hackathon, Sottomissione sottomissione, Utente richiedente){
        nonConsentito("caricare una sottomissione");
    }

    public void valutaSottomissione(Sottomissione sottomissione, Valutazione valutazione, Utente richiedente){
        nonConsentito("valutare una sottomissione");
    }

    public void proclamaVincitore(Hackathon hackathon, Team teamVincitore, Utente richiedente){
        nonConsentito("proclamare il vincitore");
    }

    public String getNome(){
        return nome;
    }

    public abstract StatoHackathon prossimo(Hackathon hackathon);

    private void nonConsentito(String azione){
        throw new IllegalStateException("Impossibile " + azione + " nello stato: " + nome);
    }

}
