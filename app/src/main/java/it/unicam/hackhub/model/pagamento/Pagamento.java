package it.unicam.hackhub.model.pagamento;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.hackathon.Hackathon;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Rappresenta l'operazione di pagamento del premio in denaro destinato al team vincitore di un {@link Hackathon}.
 * Traccia l'importo, la data di creazione, lo stato dell'erogazione ({@link StatoPagamento}),
 * l'eventuale identificativo della transazione o il motivo di fallimento.
 */
@Entity
public class Pagamento extends Entita {

    @ManyToOne(optional = false)
    @JoinColumn(name = "hackathon_id")
    private Hackathon hackathon;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_vincitore")
    private Team teamVincitore;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal importoVincita;

    @Column(nullable = false)
    private LocalDateTime data;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoPagamento stato;

    private String idTransazione;

    @Column(length = 500)
    private String motivoFallimento;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Pagamento(){}

    /**
     * Crea un nuovo pagamento nello stato {@link StatoPagamento#DA_EROGARE} associato
     * all'hackathon e al relativo team vincitore.
     *
     * @param hackathon l'hackathon concluso per cui predisporre il pagamento
     * @param data      la data e l'ora di registrazione del pagamento
     * @throws IllegalStateException se per l'hackathon indicato non è ancora stato proclamato un team vincitore
     */
    public Pagamento(Hackathon hackathon, LocalDateTime data) {
        Team vincitore = hackathon.getTeamVincitore();
        if (vincitore == null)
            throw new OperazioneNonConsentitaException("Nessun vincitore proclamato per questo hackathon.");
        this.hackathon = hackathon;
        this.teamVincitore = vincitore;
        this.importoVincita = hackathon.getPremioInDenaro();
        this.stato = StatoPagamento.DA_EROGARE;
        this.data = data;
    }

    /**
     * Contrassegna il pagamento come {@link StatoPagamento#EROGATO} registrando l'identificativo della transazione.
     *
     * @param idTransazione il codice identificativo della transazione eseguita
     * @throws IllegalStateException se il pagamento non si trova nello stato {@link StatoPagamento#DA_EROGARE}
     */
    public void segnaErogato(String idTransazione) {
        verificaDaErogare();
        this.idTransazione = idTransazione;
        this.stato = StatoPagamento.EROGATO;
    }

    /**
     * Contrassegna il pagamento come {@link StatoPagamento#FALLITO} salvando la motivazione dell'errore.
     *
     * @param motivo la descrizione del motivo per cui l'erogazione non è andata a buon fine
     * @throws IllegalStateException se il pagamento non si trova nello stato {@link StatoPagamento#DA_EROGARE}
     */
    public void segnaFallito(String motivo) {
        verificaDaErogare();
        this.motivoFallimento = motivo;
        this.stato = StatoPagamento.FALLITO;
    }

    /**
     * Verifica se il pagamento è stato completato con successo.
     *
     * @return {@code true} se lo stato è {@link StatoPagamento#EROGATO}, {@code false} altrimenti
     */
    public boolean isErogato() { return stato == StatoPagamento.EROGATO; }

    private void verificaDaErogare() {
        if (stato != StatoPagamento.DA_EROGARE)
            throw new OperazioneNonConsentitaException("Pagamento già concluso.");
    }

    /**
     * Restituisce il team vincitore beneficiario del pagamento.
     *
     * @return il {@link Team} vincitore
     */
    public Team getTeamVincitore() {return teamVincitore;}

    /**
     * Restituisce l'importo del premio da corrispondere.
     *
     * @return l'importo della vincita
     */
    public BigDecimal getImportoVincita() {return importoVincita;}

    /**
     * Restituisce l'hackathon a cui il pagamento si riferisce.
     *
     * @return l'istanza di {@link Hackathon} associata
     */
    public Hackathon getHackathon() {return hackathon;}

    /**
     * Restituisce la data e l'ora di creazione del pagamento.
     *
     * @return il timestamp del pagamento
     */
    public LocalDateTime getData() {return data;}

    /**
     * Restituisce lo stato corrente del pagamento.
     *
     * @return lo {@link StatoPagamento} attuale
     */
    public StatoPagamento getStato() {return stato;}

    /**
     * Restituisce l'identificativo della transazione esterna, se erogato.
     *
     * @return l'ID della transazione, oppure {@code null} se non ancora erogato o fallito
     */
    public String getIdTransazione() {return idTransazione;}

    /**
     * Restituisce il motivo del fallimento dell'erogazione, se presente.
     *
     * @return la descrizione dell'errore, oppure {@code null} se non fallito
     */
    public String getMotivoFallimento() {return motivoFallimento;}
}

