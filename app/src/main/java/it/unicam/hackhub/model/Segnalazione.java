package it.unicam.hackhub.model;

import it.unicam.hackhub.model.stato.StatoSegnalazione;

import java.time.LocalDate;

public class Segnalazione {
    private long id;
    private Team team;
    private Utente mentore;
    private StatoSegnalazione statoSegnalazione;
    private Hackathon hackathon;
    private LocalDate dataSegnalazione;
    private String descrizione;

    public Segnalazione(Team team, Utente mentore, String descrizione){
        //TODO metodo per creare id
        this.team = team;
        this.mentore = mentore;
        this.hackathon = team.getHackatonInCorso();
        this.statoSegnalazione = StatoSegnalazione.APERTA;
        this.dataSegnalazione = LocalDate.now();
        this.descrizione = descrizione;
    }

    public long getId() {
        return id;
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

    public void setStatoSegnalazione(StatoSegnalazione statoSegnalazione) throws Exception {
        if(this.statoSegnalazione != StatoSegnalazione.APERTA)
            throw new Exception("Segnalazione già lavorata");
        this.statoSegnalazione = statoSegnalazione;
    }

    public void respingi() throws Exception {
        setStatoSegnalazione(StatoSegnalazione.RIFIUTATA);
    }

    public void squalificaTeam() throws Exception {
        if(!hackathon.eliminaTeam(team))
            throw new Exception("Team non presente.");
        setStatoSegnalazione(StatoSegnalazione.ACCETTATA);
    }
}
