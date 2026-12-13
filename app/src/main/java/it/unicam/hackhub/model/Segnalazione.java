package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;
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
        verificaValidita(team, mentore);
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

    private void setStatoSegnalazione(StatoSegnalazione statoSegnalazione, Utente organizzatore) {
        hackathon.verificaOrganizzatore(organizzatore);
        verificaLavorazione();
        this.statoSegnalazione = statoSegnalazione;
    }

    public void accetta(Utente organizzatore){
        setStatoSegnalazione(StatoSegnalazione.ACCETTATA, organizzatore);
        hackathon.eliminaTeam(team);
    }

    public void respingi(Utente organizzatore) {
        setStatoSegnalazione(StatoSegnalazione.RIFIUTATA, organizzatore);
    }

    private void verificaLavorazione(){
        if(statoSegnalazione != StatoSegnalazione.APERTA)
            throw new IllegalStateException("Segnalazione già lavorata.");
    }

    private void verificaValidita(Team team, Utente mentore){
        if(!team.getHackatonInCorso().getMentori().contains(mentore))
            throw new AccessoNegatoException("Solo i mentori possono inviare una segnalazione.");
    }
}
