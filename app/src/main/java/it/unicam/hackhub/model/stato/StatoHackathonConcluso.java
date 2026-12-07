package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.Hackathon.Hackathon;

public class StatoHackathonConcluso extends StatoHackathon{
    public StatoHackathonConcluso(){
        super("Concluso");
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return this;
    }
}
