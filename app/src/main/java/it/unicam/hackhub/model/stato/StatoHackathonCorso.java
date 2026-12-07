package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;

import java.time.LocalDate;

public class StatoHackathonCorso extends StatoHackathon{
    public StatoHackathonCorso(){
        super("In corso");
    }

    public void caricaSottomissione(Hackathon hackathon, Sottomissione sottomissione, Utente richiedente){
        hackathon.addSottomissione(sottomissione, richiedente);
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return LocalDate.now().isAfter(hackathon.getDataFine()) ? new StatoHackathonValutazione() : this;
    }

}
