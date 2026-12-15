package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;
import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Rappresenta il progetto o elaborato inviato da un {@link Team} nell'ambito di un {@link Hackathon}.
 * Memorizza il nome del progetto, il collegamento alle risorse (es. repository),
 * la data di invio e l'eventuale {@link Valutazione} assegnata dal giudice.
 */
@Entity
public class Sottomissione extends Entita{

    @Column(nullable = false) private String nome;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_id")
    private Team team;

    @Column(nullable = false) private LocalDate dataSottomissione;
    @Column(nullable = false) private String link;

    @Embedded
    private Valutazione valutazione;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Sottomissione(){}

    /**
     * Crea una nuova sottomissione non ancora valutata associata al team specificato.
     *
     * @param nome il titolo o nome identificativo del progetto
     * @param team il {@link Team} autore della sottomissione
     * @param link il collegamento all'elaborato o repository del progetto
     */
    public Sottomissione(String nome, Team team, String link) {
        this.nome = nome;
        this.team = team;
        this.dataSottomissione = LocalDate.now();
        this.link = link;
        this.valutazione = null;
    }

    /**
     * Restituisce il nome della sottomissione.
     *
     * @return il titolo del progetto
     */
    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Restituisce il team che ha inviato la sottomissione.
     *
     * @return il {@link Team} autore
     */
    public Team getTeam() {
        return team;
    }

    /**
     * Restituisce la data in cui la sottomissione è stata registrata.
     *
     * @return la data di invio
     */
    public LocalDate getDataSottomissione() {
        return dataSottomissione;
    }

    /**
     * Restituisce il collegamento al progetto sottomesso.
     *
     * @return l'URL o riferimento al progetto
     */
    public String getLink(){
        return link;
    }

    private void setLink(String link){
        this.link = link;
    }

    /**
     * Aggiorna il nome e il link della sottomissione verificando che l'utente
     * richiedente appartenga al team autore.
     *
     * @param nome        il nuovo nome del progetto
     * @param link        il nuovo collegamento al progetto
     * @param richiedente l'{@link Utente} che richiede la modifica
     * @throws AccessoNegatoException se il richiedente non fa parte dei componenti del team
     */
    public void aggiorna(String nome, String link, Utente richiedente){
        if(!team.getComponenti().contains(richiedente))
            throw new AccessoNegatoException("Solo un componente del team può aggiornare una sottomissione.");
        setNome(nome);
        setLink(link);
    }

    /**
     * Restituisce la valutazione assegnata alla sottomissione.
     *
     * @return la {@link Valutazione} ricevuta, oppure {@code null} se non ancora valutata
     */
    public Valutazione getValutazione() {
        return valutazione;
    }

    /**
     * Assegna una valutazione alla sottomissione.
     *
     * @param valutazione la {@link Valutazione} espressa dal giudice
     */
    public void setValutazione(Valutazione valutazione){
        this.valutazione = valutazione;
    }

    /**
     * Verifica se la sottomissione ha già ricevuto una valutazione.
     *
     * @return {@code true} se è presente una valutazione, {@code false} altrimenti
     */
    public boolean valutata(){
        return valutazione != null;
    }
}
