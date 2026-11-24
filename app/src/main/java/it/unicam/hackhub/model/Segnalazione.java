package it.unicam.hackhub.model;

import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoSegnalazione;

import java.time.LocalDate;
import java.util.NoSuchElementException;

public class Segnalazione extends Entita{
    private Team team;
    private Utente mentore;
    private StatoSegnalazione statoSegnalazione;
    private Hackathon hackathon;
    private LocalDate dataSegnalazione;
    private String descrizione;

    public Segnalazione(Team team, Utente mentore, String descrizione){
        this.team = team;
        this.mentore = mentore;
        this.hackathon = team.getHackatonInCorso();
        this.statoSegnalazione = StatoSegnalazione.APERTA;
        this.dataSegnalazione = LocalDate.now();
        this.descrizione = descrizione;
    }

    public Team getTeam() {
        return team;
    }

    public Utente getMentore() {
        return mentore;
    }

    public StatoSegnalazione getStatoSegnalazione() {
        return statoSegnalazione;
    }

    public Hackathon getHackathon() {
        return hackathon;
    }

    public LocalDate getDataSegnalazione() {
        return dataSegnalazione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setStatoSegnalazione(StatoSegnalazione statoSegnalazione) {
        if(this.statoSegnalazione != StatoSegnalazione.APERTA)
            throw new IllegalStateException("Segnalazione già lavorata");
        this.statoSegnalazione = statoSegnalazione;
    }

    public void respingi() {
        setStatoSegnalazione(StatoSegnalazione.RIFIUTATA);
    }

    public void squalificaTeam() {
        if(!hackathon.eliminaTeam(team))
            throw new NoSuchElementException("Team non presente.");
        setStatoSegnalazione(StatoSegnalazione.ACCETTATA);
    }
}
