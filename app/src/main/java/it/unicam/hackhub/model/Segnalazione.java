package it.unicam.hackhub.model;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoSegnalazione;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.NoSuchElementException;

@Entity
public class Segnalazione extends Entita{

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_id")
    private Team team;

    @ManyToOne(optional = false)
    @JoinColumn(name = "mentore_id")
    private Utente mentore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoSegnalazione statoSegnalazione;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hackathon_id")
    private Hackathon hackathon;

    @Column(nullable = false)
    private LocalDate dataSegnalazione;

    @Column(length = 1000)
    private String descrizione;

    protected Segnalazione(){}

    public Segnalazione(Team team, Utente mentore, String descrizione){
        this.team = team;
        this.mentore = mentore;
        this.hackathon = team.getHackatonInCorso();
        hackathon.verificaMentore(mentore);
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
}
