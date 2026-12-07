package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.hackathon.Hackathon;

public class StatoHackathonValutazione extends StatoHackathon{
    public StatoHackathonValutazione(){
        super("In valutazione");
    }

    public void verificaValutazione(Hackathon hackathon){}

    public void verificaProclamazione(Hackathon hackathon, boolean tutteValutate){
        if(!tutteValutate)
            throw new IllegalStateException("Non tutte le sottomissioni sono state valutate.");
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return hackathon.getTeamVincitore() == null ? this : new StatoHackathonConcluso();
    }
}
