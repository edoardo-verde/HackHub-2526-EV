package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.time.LocalDate;

public class StatoHackathonIscrizione extends StatoHackathon{

    public StatoHackathonIscrizione(){
        super("In iscrizione");
    }

    public void iscriviTeam(Hackathon hackathon, Team team, Utente richiedente){
        hackathon.iscriviTeam(team, richiedente);
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return LocalDate.now().isBefore(hackathon.getDataInizio()) ? this : new StatoHackathonCorso();
    }
}