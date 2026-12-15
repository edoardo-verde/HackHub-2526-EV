package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Rappresenta un team di utenti che collaborano per partecipare a un {@link Hackathon}.
 * Gestisce i componenti del gruppo, il riferimento all'hackathon attualmente in corso
 * e i {@link DatiPagamento} per l'eventuale accredito dei premi.
 */
@Entity
public class Team extends Entita{

    @Column(nullable = false, unique = true)
    private String nome;

    @OneToMany(mappedBy = "team")
    private Set<Utente> componenti = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "hackathon_in_corso_id")
    private Hackathon hackatonInCorso;

    @Embedded
    private DatiPagamento datiPagamento;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Team(){}

    /**
     * Crea un nuovo team con il nome specificato e vi aggiunge subito l'utente fondatore.
     *
     * @param nome      il nome univoco del team
     * @param fondatore l'{@link Utente} che crea e fonda il team
     * @throws IllegalStateException se l'utente fondatore fa già parte di un altro team
     */
    public Team(String nome, Utente fondatore){
        this.nome = nome;
        aggiungiUtente(fondatore);
    }

    /**
     * Restituisce il nome univoco del team.
     *
     * @return il nome del team
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Restituisce l'insieme degli utenti che fanno parte del team.
     *
     * @return l'insieme dei componenti ({@link Utente})
     */
    public Set<Utente> getComponenti(){
        return this.componenti;
    }

    /**
     * Aggiunge un nuovo utente al team associando bidirezionalmente le due entità.
     *
     * @param utente l'{@link Utente} da aggiungere al team
     * @throws IllegalStateException se il team è attualmente impegnato in un hackathon
     *                               o se l'utente appartiene già a un altro team
     */
    public void aggiungiUtente(Utente utente){
        if(teamImpegnato())
            throw new OperazioneNonConsentitaException("Impossibile modificare il team se è impegnato in un hackathon");
        if(utente.hasTeam())
            throw new OperazioneNonConsentitaException("L'utente appartiene già a un altro team.");

        componenti.add(utente);
        utente.setTeam(this);
    }

    /**
     * Rimuove un utente dal team sciogliendo l'associazione tra le due entità.
     *
     * @param utente l'{@link Utente} da rimuovere dal team
     * @throws IllegalStateException    se il team è attualmente impegnato in un hackathon
     * @throws IllegalArgumentException se l'utente non risulta presente nel team
     */
    public void eliminaUtente(Utente utente){
        if(teamImpegnato())
            throw new OperazioneNonConsentitaException("Impossibile modificare il team se è impegnato in un hackathon");
        if(!componenti.remove(utente))
            throw new IllegalArgumentException("Utente non presente nel team.");
        utente.setTeam(null);
    }

    /**
     * Restituisce l'hackathon a cui il team sta attualmente partecipando.
     *
     * @return l'{@link Hackathon} in corso per il team
     * @throws IllegalStateException se il team non è iscritto ad alcun hackathon attivo
     */
    public Hackathon getHackatonInCorso(){
        if(hackatonInCorso == null)
            throw new OperazioneNonConsentitaException("Il team non sta partecipando ad alcun hackathon.");
        return this.hackatonInCorso;
    }

    /**
     * Imposta o rimuove l'hackathon in corso associato al team.
     *
     * @param hackathon l'{@link Hackathon} a cui il team si iscrive, oppure {@code null} per liberarlo
     */
    public void setHackatonInCorso(Hackathon hackathon){this.hackatonInCorso = hackathon;}

    /**
     * Verifica se il team è attualmente impegnato nella partecipazione a un hackathon.
     *
     * @return {@code true} se è associato un hackathon in corso, {@code false} altrimenti
     */
    public boolean teamImpegnato(){
        return hackatonInCorso != null;
    }

    /**
     * Imposta i dati di pagamento del team per la riscossione di eventuali vincite.
     *
     * @param richiedente l'{@link Utente} che effettua la configurazione (deve essere membro del team)
     * @param dati        i {@link DatiPagamento} da associare al team (non possono essere {@code null})
     * @throws AccessoNegatoException se il richiedente non appartiene al team
     * @throws NullPointerException   se {@code dati} è {@code null}
     */
    public void impostaDatiPagamento(Utente richiedente, DatiPagamento dati){
        if(!componenti.contains(richiedente))
            throw new AccessoNegatoException("Solo un componente del team può impostare i dati di pagamento");
        this.datiPagamento = Objects.requireNonNull(dati);
    }

    /**
     * Restituisce i dati di pagamento configurati per il team, se presenti.
     *
     * @return un {@link Optional} contenente i {@link DatiPagamento}, oppure vuoto se non ancora impostati
     */
    public Optional<DatiPagamento> getDatiPagamento(){
        return Optional.ofNullable(datiPagamento);
    }

}

