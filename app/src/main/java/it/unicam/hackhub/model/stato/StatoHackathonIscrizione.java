package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public class StatoHackathonIscrizione extends StatoHackathon{

    public StatoHackathonIscrizione(){
        super("In iscrizione");
    }

    public void verificaIscrizione(Hackathon hackathon, LocalDate oggi){
        if(oggi.isBefore(hackathon.getInizioIscrizioni()))
            throw new OperazioneNonConsentitaException("Le iscrizioni sono chiuse.");
    }

    @Override
    public String getCodice() {
        return "IN_ISCRIZIONE";
    }

    @Override
    public StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi) {
        return oggi.isBefore(hackathon.getDataInizio()) ? this : new StatoHackathonCorso();
    }
}