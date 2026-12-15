package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class StatoHackathonValutazione extends StatoHackathon{
    public StatoHackathonValutazione(){
        super("In valutazione");
    }

    public void verificaValutazione(Hackathon hackathon){}

    public void verificaProclamazione(Hackathon hackathon, boolean tutteValutate){
        if(!tutteValutate)
            throw new OperazioneNonConsentitaException("Non tutte le sottomissioni sono state valutate.");
    }

    @Override
    public String getCodice() {
        return "IN_VALUTAZIONE";
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi) {
        return hackathon.getTeamVincitore() == null ? this : new StatoHackathonConcluso();
    }
}
