package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class StatoHackathonConcluso extends StatoHackathon{
    public StatoHackathonConcluso(){
        super("Concluso");
    }

    @Override
    public String getCodice() {
        return "CONCLUSO";
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi) {
        return this;
    }
}
