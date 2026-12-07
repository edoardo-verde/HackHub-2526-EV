package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;

public class StatoHackathonValutazione extends StatoHackathon{
    public StatoHackathonValutazione(){
        super("In valutazione");
    }

    public void valutaSottomissione(Sottomissione sottomissione, Valutazione valutazione, Utente richiedente){
        sottomissione.setValutazione(valutazione, richiedente);
    }

    public void proclamaVincitore(Hackathon hackathon, Team teamVincitore, Utente richiedente){
        hackathon.setTeamVincitore(teamVincitore, richiedente);
        hackathon.setStato(new StatoHackathonConcluso());
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return this;
    }
}
