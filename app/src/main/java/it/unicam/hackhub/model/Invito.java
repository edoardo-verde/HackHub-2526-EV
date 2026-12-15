package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.stato.StatoInvito;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Rappresenta un invito inviato da un membro di un {@link Team} a un altro {@link Utente}
 * per unirsi al gruppo. Gestisce il ciclo di vita della proposta tramite lo stato
 * ({@link StatoInvito}), consentendone l'accettazione o il rifiuto da parte del destinatario.
 */
@Entity
public class Invito extends Entita{

    @ManyToOne(optional = false)
    @JoinColumn(name = "mittente_id")
    private Utente mittente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "invitato_id")
    private Utente invitato;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_id")
    private Team team;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoInvito stato;

    @Column(nullable = false)
    private LocalDateTime dataInvio;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Invito(){}

    /**
     * Crea un nuovo invito nello stato {@link StatoInvito#PENDENTE} associato al team del mittente.
     *
     * @param mittente l'{@link Utente} che invia l'invito (deve già appartenere a un team)
     * @param invitato l'{@link Utente} destinatario dell'invito
     * @throws IllegalStateException se il mittente non appartiene ad alcun team
     */
    public Invito(Utente mittente, Utente invitato){
        if(!mittente.hasTeam())
            throw new OperazioneNonConsentitaException("Nessun team in cui invitare il destinatario.");
        this.mittente = mittente;
        this.invitato = invitato;
        this.team = mittente.getTeam();
        this.stato = StatoInvito.PENDENTE;
        this.dataInvio = LocalDateTime.now();
    }

    /**
     * Restituisce l'utente destinatario dell'invito.
     *
     * @return l'{@link Utente} invitato
     */
    public Utente getInvitato() {
        return invitato;
    }

    /**
     * Restituisce l'utente che ha inviato l'invito.
     *
     * @return l'{@link Utente} mittente
     */
    public Utente getMittente() {return mittente;}

    /**
     * Restituisce il team a cui l'utente è stato invitato a partecipare.
     *
     * @return il {@link Team} di riferimento
     */
    public Team getTeam() {
        return team;
    }

    /**
     * Restituisce lo stato attuale dell'invito.
     *
     * @return lo {@link StatoInvito} corrente
     */
    public StatoInvito getStato() {
        return stato;
    }

    /**
     * Restituisce la data e l'ora in cui l'invito è stato inviato.
     *
     * @return il timestamp di invio
     */
    public LocalDateTime getDataInvio(){return dataInvio;}

    private void setStato(StatoInvito stato) {
        this.stato = stato;
    }

    /**
     * Accetta l'invito, aggiunge il destinatario al team e imposta lo stato su {@link StatoInvito#ACCETTATO}.
     *
     * @param richiedente l'utente che esegue l'operazione (deve coincidere con il destinatario dell'invito)
     * @throws AccessoNegatoException se il richiedente non è il destinatario dell'invito
     * @throws IllegalStateException  se l'invito non è più pendente o se l'utente fa già parte di un team
     */
    public void accettaInvito(Utente richiedente){
        verificaRichiedente(richiedente);
        verificaPendente();
        if(invitato.hasTeam())
            throw new OperazioneNonConsentitaException("L'utente fa già parte di un team.");
        team.aggiungiUtente(invitato);
        setStato(StatoInvito.ACCETTATO);
    }

    /**
     * Rifiuta l'invito impostando lo stato su {@link StatoInvito#RIFIUTATO}.
     *
     * @param richiedente l'utente che esegue l'operazione (deve coincidere con il destinatario dell'invito)
     * @throws AccessoNegatoException se il richiedente non è il destinatario dell'invito
     * @throws IllegalStateException  se l'invito è già stato gestito
     */
    public void rifiutaInvito(Utente richiedente){
        verificaRichiedente(richiedente);
        verificaPendente();
        setStato(StatoInvito.RIFIUTATO);
    }

    /**
     * Verifica se l'utente specificato coincide con il destinatario dell'invito.
     *
     * @param utente l'utente da verificare
     * @return {@code true} se l'utente è il destinatario, {@code false} altrimenti
     */
    public boolean isDestinatario(Utente utente){
        return utente.equals(this.invitato);
    }

    private void verificaRichiedente(Utente richiedente){
        if(!isDestinatario(richiedente))
            throw new AccessoNegatoException("Solo il destinatario può rispondere all'invito.");
    }

    private void verificaPendente() {
        if (stato != StatoInvito.PENDENTE)
            throw new OperazioneNonConsentitaException("Invito già gestito");
    }
}
