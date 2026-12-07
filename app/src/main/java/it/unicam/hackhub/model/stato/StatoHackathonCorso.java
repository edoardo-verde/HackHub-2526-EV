package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class StatoHackathonCorso extends StatoHackathon{
    public StatoHackathonCorso(){
        super("In corso");
    }

    public void verificaSottomissioni(Hackathon hackathon){
        if(LocalDate.now().isAfter(hackathon.getDataFine()))
            throw new IllegalStateException("La scadenza delle sottomissioni è passata.");
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon) {
        return LocalDate.now().isAfter(hackathon.getDataFine()) ? new StatoHackathonValutazione() : this;
    }

}
