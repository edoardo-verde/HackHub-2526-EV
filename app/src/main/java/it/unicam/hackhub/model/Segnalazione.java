package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoSegnalazione;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.NoSuchElementException;

/**
 * Rappresenta una segnalazione effettuata da un mentore nei confronti di un {@link Team}
 * partecipante a un {@link Hackathon} per presunte violazioni del regolamento.
 * Gestisce il ciclo di vita della segnalazione tramite lo stato ({@link StatoSegnalazione}),
 * consentendo all'organizzatore di accettarla (con conseguente squalifica del team) o respingerla.
 */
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

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Segnalazione(){}

    /**
     * Crea una nuova segnalazione nello stato {@link StatoSegnalazione#APERTA} a carico
     * di un team per l'hackathon a cui è attualmente iscritto.
     *
     * @param team        il {@link Team} oggetto della segnalazione
     * @param mentore     l'{@link Utente} mentore che inoltra la segnalazione
     * @param descrizione la descrizione dettagliata del motivo della segnalazione
     * @throws AccessoNegatoException se l'utente indicato non è un mentore dell'hackathon del team
     */
    public Segnalazione(Team team, Utente mentore, String descrizione){
        this.team = team;
        this.mentore = mentore;
        this.hackathon = team.getHackatonInCorso();
        hackathon.verificaMentore(mentore);
        this.statoSegnalazione = StatoSegnalazione.APERTA;
        this.dataSegnalazione = LocalDate.now();
        this.descrizione = descrizione;
    }

    /**
     * Restituisce il team oggetto della segnalazione.
     *
     * @return il {@link Team} segnalato
     */
    public Team getTeam() {
        return team;
    }

    /**
     * Restituisce il mentore che ha effettuato la segnalazione.
     *
     * @return l'{@link Utente} mentore autore della segnalazione
     */
    public Utente getMentore() {
        return mentore;
    }

    /**
     * Restituisce lo stato attuale della segnalazione.
     *
     * @return lo {@link StatoSegnalazione} corrente
     */
    public StatoSegnalazione getStatoSegnalazione() {
        return statoSegnalazione;
    }

    /**
     * Restituisce l'hackathon nel contesto del quale è stata creata la segnalazione.
     *
     * @return l'istanza di {@link Hackathon} associata
     */
    public Hackathon getHackathon() {
        return hackathon;
    }

    /**
     * Restituisce la data in cui è stata registrata la segnalazione.
     *
     * @return la data della segnalazione
     */
    public LocalDate getDataSegnalazione() {
        return dataSegnalazione;
    }

    /**
     * Restituisce la descrizione dettagliata della segnalazione.
     *
     * @return il testo descrittivo della segnalazione
     */
    public String getDescrizione() {
        return descrizione;
    }

    private void setStatoSegnalazione(StatoSegnalazione statoSegnalazione, Utente organizzatore) {
        hackathon.verificaOrganizzatore(organizzatore);
        verificaLavorazione();
        this.statoSegnalazione = statoSegnalazione;
    }

    /**
     * Accetta la segnalazione impostando lo stato su {@link StatoSegnalazione#ACCETTATA}
     * ed esclude il team segnalato dall'hackathon.
     *
     * @param organizzatore l'{@link Utente} che approva la segnalazione (deve essere l'organizzatore)
     * @throws AccessoNegatoException se l'utente non è l'organizzatore dell'hackathon
     * @throws IllegalStateException  se la segnalazione è già stata lavorata in precedenza
     */
    public void accetta(Utente organizzatore){
        setStatoSegnalazione(StatoSegnalazione.ACCETTATA, organizzatore);
        hackathon.eliminaTeam(team);
    }

    /**
     * Respinge la segnalazione impostando lo stato su {@link StatoSegnalazione#RIFIUTATA},
     * mantenendo il team in gara.
     *
     * @param organizzatore l'{@link Utente} che respinge la segnalazione (deve essere l'organizzatore)
     * @throws AccessoNegatoException se l'utente non è l'organizzatore dell'hackathon
     * @throws IllegalStateException  se la segnalazione è già stata lavorata in precedenza
     */
    public void respingi(Utente organizzatore) {
        setStatoSegnalazione(StatoSegnalazione.RIFIUTATA, organizzatore);
    }

    private void verificaLavorazione(){
        if(statoSegnalazione != StatoSegnalazione.APERTA)
            throw new OperazioneNonConsentitaException("Segnalazione già lavorata.");
    }
}

