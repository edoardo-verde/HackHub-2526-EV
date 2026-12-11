package it.unicam.hackhub.model;

import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;

import java.time.LocalDateTime;

public class Call extends Entita{
    private final RichiestaSupporto richiesta;
    private final Utente mentore;
    private final String idPrenotazione;
    private final LocalDateTime inizio, fine;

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
