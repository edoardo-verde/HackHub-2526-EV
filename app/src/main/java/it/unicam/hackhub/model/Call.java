package it.unicam.hackhub.model;

import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "call_supporto")
public class Call extends Entita{

    @OneToOne(optional = false)
    @JoinColumn(name = "richiesta_id")
    private RichiestaSupporto richiesta;

    @ManyToOne(optional = false)
    @JoinColumn(name = "mentore_id")
    private Utente mentore;

    @Column(nullable = false)
    private String idPrenotazione;


    @Column(nullable = false) private LocalDateTime inizio;
    @Column(nullable = false) private LocalDateTime fine;

    protected Call(){}

    protected Call(RichiestaSupporto richiesta, Utente mentore, PrenotazioneCalendar p) {  // la crea solo RichiestaSupporto
        this.richiesta = richiesta;
        this.mentore = mentore;
        this.idPrenotazione = p.id();
        this.inizio = p.inizio();
        this.fine = p.fine();
    }

    public RichiestaSupporto getRichiesta() {
        return richiesta;
    }

    public Utente getMentore() {
        return mentore;
    }

    public String getIdPrenotazione() {
        return idPrenotazione;
    }

    public LocalDateTime getInizio() {
        return inizio;
    }

    public LocalDateTime getFine() {
        return fine;
    }
}
