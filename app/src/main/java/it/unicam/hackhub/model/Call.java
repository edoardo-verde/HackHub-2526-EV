package it.unicam.hackhub.model;

import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Rappresenta una call di supporto pianificata tra un mentore e un team
 * in risposta a una {@link RichiestaSupporto}.
 * Memorizza i riferimenti alla richiesta, al mentore coinvolto e ai dettagli
 * della prenotazione registrata sul sistema di calendario esterno.
 */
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

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Call(){}

    /**
     * Crea una nuova call di supporto a partire da una richiesta, dal mentore
     * che la prende in carico e dai dati della prenotazione sul calendario.
     *
     * @param richiesta la {@link RichiestaSupporto} a cui la call fa riferimento
     * @param mentore   l'{@link Utente} con ruolo di mentore che terrà la call
     * @param p         i dettagli della prenotazione ({@link PrenotazioneCalendar}) con ID, inizio e fine
     */
    protected Call(RichiestaSupporto richiesta, Utente mentore, PrenotazioneCalendar p) {  // la crea solo RichiestaSupporto
        this.richiesta = richiesta;
        this.mentore = mentore;
        this.idPrenotazione = p.id();
        this.inizio = p.inizio();
        this.fine = p.fine();
    }

    /**
     * Restituisce la richiesta di supporto associata a questa call.
     *
     * @return la {@link RichiestaSupporto} collegata
     */
    public RichiestaSupporto getRichiesta() {
        return richiesta;
    }

    /**
     * Restituisce il mentore che partecipa alla call di supporto.
     *
     * @return l'{@link Utente} mentore
     */
    public Utente getMentore() {
        return mentore;
    }

    /**
     * Restituisce l'identificativo univoco della prenotazione sul calendario esterno.
     *
     * @return l'ID della prenotazione
     */
    public String getIdPrenotazione() {
        return idPrenotazione;
    }

    /**
     * Restituisce la data e l'ora di inizio della call.
     *
     * @return il timestamp di inizio
     */
    public LocalDateTime getInizio() {
        return inizio;
    }

    /**
     * Restituisce la data e l'ora di fine della call.
     *
     * @return il timestamp di fine
     */
    public LocalDateTime getFine() {
        return fine;
    }
}
