package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class StatoHackathonCorso extends StatoHackathon{
    public StatoHackathonCorso(){
        super("In corso");
    }

    public void verificaSottomissioni(Hackathon hackathon){}

    public void verificaSupporto(Hackathon hackathon){}

    @Override
    public String getCodice() {
        return "IN_CORSO";
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi) {
        return oggi.isAfter(hackathon.getDataFine()) ? new StatoHackathonValutazione() : this;
    }

}
