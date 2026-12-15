package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoRichiestaSupporto;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Rappresenta una richiesta di supporto inviata da un membro di un {@link Team}
 * durante lo svolgimento di un {@link Hackathon}.
 * Gestisce lo stato della richiesta ({@link StatoRichiestaSupporto}) e l'eventuale
 * pianificazione di una {@link Call} da parte di un mentore.
 */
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

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected RichiestaSupporto(){}

    /**
     * Crea una nuova richiesta di supporto nello stato {@link StatoRichiestaSupporto#APERTA}
     * per l'hackathon attualmente in corso del team a cui appartiene l'autore.
     *
     * @param autore      l'{@link Utente} membro del team che invia la richiesta
     * @param descrizione la descrizione dettagliata del problema o della necessità di supporto
     * @throws IllegalArgumentException se la descrizione è {@code null} o vuota
     * @throws AccessoNegatoException   se il team dell'autore non risulta iscritto all'hackathon
     * @throws IllegalStateException    se lo stato attuale dell'hackathon non consente richieste di supporto
     */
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

    /**
     * Registra una {@link Call} di supporto in risposta alla richiesta e aggiorna
     * lo stato su {@link StatoRichiestaSupporto#CALL_PROGRAMMATA}.
     *
     * @param mentore      l'{@link Utente} mentore che prende in carico la richiesta
     * @param prenotazione i dettagli della prenotazione ({@link PrenotazioneCalendar}) creata sul calendario
     * @return l'istanza di {@link Call} appena generata e associata alla richiesta
     * @throws AccessoNegatoException se l'utente non è uno dei mentori dell'hackathon
     * @throws IllegalStateException  se la richiesta non si trova nello stato {@link StatoRichiestaSupporto#APERTA}
     */
    public Call registraCall(Utente mentore, PrenotazioneCalendar prenotazione){
        verificaGestibileDa(mentore);
        this.call = new Call(this, mentore, prenotazione);
        this.stato = StatoRichiestaSupporto.CALL_PROGRAMMATA;
        return call;
    }

    /**
     * Verifica che la richiesta sia ancora aperta e che l'utente indicato sia autorizzato
     * a gestirla in qualità di mentore dell'hackathon.
     *
     * @param richiedente l'{@link Utente} di cui verificare i permessi
     * @throws AccessoNegatoException se il richiedente non fa parte dei mentori dell'hackathon
     * @throws IllegalStateException  se la richiesta è già stata gestita
     */
    public void verificaGestibileDa(Utente richiedente){
        if (!hackathon.getMentori().contains(richiedente))
            throw new AccessoNegatoException("Solo un mentore dell'hackathon può proporre una call.");
        if (stato != StatoRichiestaSupporto.APERTA)
            throw new OperazioneNonConsentitaException("Richiesta già gestita.");
    }

    /**
     * Restituisce l'hackathon a cui si riferisce la richiesta di supporto.
     *
     * @return l'istanza di {@link Hackathon} associata
     */
    public Hackathon getHackathon() {
        return hackathon;
    }

    /**
     * Restituisce il team che ha effettuato la richiesta.
     *
     * @return il {@link Team} richiedente
     */
    public Team getTeam() {
        return team;
    }

    /**
     * Restituisce l'utente che ha materialmente inviato la richiesta.
     *
     * @return l'{@link Utente} autore della richiesta
     */
    public Utente getAutore() {
        return autore;
    }

    /**
     * Restituisce il testo descrittivo della richiesta di supporto.
     *
     * @return la descrizione della richiesta
     */
    public String getDescrizione() {
        return descrizione;
    }

    /**
     * Restituisce la data e l'ora in cui è stata creata la richiesta.
     *
     * @return il timestamp di creazione
     */
    public LocalDateTime getDataRichiesta() {
        return dataRichiesta;
    }

    /**
     * Restituisce lo stato corrente della richiesta di supporto.
     *
     * @return lo {@link StatoRichiestaSupporto} attuale
     */
    public StatoRichiestaSupporto getStato() {
        return stato;
    }

    /**
     * Restituisce la call di supporto associata alla richiesta, se programmata.
     *
     * @return l'istanza di {@link Call} pianificata, oppure {@code null} se non ancora programmata
     */
    public Call getCall() {
        return call;
    }
}
