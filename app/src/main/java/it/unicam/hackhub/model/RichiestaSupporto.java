package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoRichiestaSupporto;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class RichiestaSupporto extends Entita{

    @ManyToOne(optional = false)
    @JoinColumn(name = "hackathon_id")
    private Hackathon hackathon;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_id")
    private Team team;

    @ManyToOne(optional = false)
    @JoinColumn(name = "autore_id")
    private Utente autore;

    @Column(nullable = false, length = 1000)
    private String descrizione;

    @Column(nullable = false)
    private LocalDateTime dataRichiesta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoRichiestaSupporto stato;

    @OneToOne(mappedBy = "richiesta")
    private Call call;

    protected RichiestaSupporto(){}

    public RichiestaSupporto(Utente autore, String descrizione){
        if (descrizione == null || descrizione.isBlank())
            throw new IllegalArgumentException("Descrizione obbligatoria.");
        Team team = autore.getTeam();
        Hackathon hackathon = team.getHackatonInCorso();
        if (!hackathon.getElencoTeam().contains(team))
            throw new AccessoNegatoException("Solo un team iscritto può chiedere supporto.");
        hackathon.verificaSupporto();
        this.hackathon = hackathon;
        this.team = team;
        this.autore = autore;
        this.descrizione = descrizione;
        this.dataRichiesta = LocalDateTime.now();
        this.stato = StatoRichiestaSupporto.APERTA;
    }

    public Call registraCall(Utente mentore, PrenotazioneCalendar prenotazione){
        verificaGestibileDa(mentore);
        this.call = new Call(this, mentore, prenotazione);
        this.stato = StatoRichiestaSupporto.CALL_PROGRAMMATA;
        return call;
    }

    public void verificaGestibileDa(Utente richiedente){
        if (!hackathon.getMentori().contains(richiedente))
            throw new AccessoNegatoException("Solo un mentore dell'hackathon può proporre una call.");
        if (stato != StatoRichiestaSupporto.APERTA)
            throw new IllegalStateException("Richiesta già gestita.");
    }

    public Hackathon getHackathon() {
        return hackathon;
    }

    public Team getTeam() {
        return team;
    }

    public Utente getAutore() {
        return autore;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public LocalDateTime getDataRichiesta() {
        return dataRichiesta;
    }

    public StatoRichiestaSupporto getStato() {
        return stato;
    }

    public Call getCall() {
        return call;
    }
}
