package it.unicam.hackhub.model.hackathon;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.*;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.model.stato.StatoHackathonConcluso;
import it.unicam.hackhub.model.stato.StatoHackathonIscrizione;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDate;

@Entity
/**
 * Rappresenta un evento Hackathon all'interno del sistema.
 * Gestisce il ciclo di vita dell'evento tramite il pattern State ({@link StatoHackathon}),
 * l'iscrizione dei team, la gestione dello staff, l'invio e la valutazione delle sottomissioni
 * e la proclamazione del team vincitore.
 */
public class Hackathon extends Entita {
    @Column(nullable = false) private String nome;
    @Column(nullable = false) private String luogo;

    @Column(nullable = false) private LocalDate inizioIscrizioni;
    @Column(nullable = false) private LocalDate scadenzaIscrizioni;
    @Column(nullable = false) private LocalDate dataInizio;
    @Column(nullable = false) private LocalDate dataFine;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal premioInDenaro;

    private int dimensioneMaxTeam;

    @ManyToOne(optional = false)
    @JoinColumn(name = "giudice_id")
    private Utente giudice;

    @ManyToOne(optional = false)
    @JoinColumn(name = "organizzatore_id")
    private Utente organizzatore;

    @ManyToMany
    @JoinTable(name = "hackathon_mentori",
            joinColumns = @JoinColumn(name = "hackathon_id"),
            inverseJoinColumns = @JoinColumn(name = "mentore_id"))
    private Set<Utente> mentori = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "hackathon_team",
            joinColumns = @JoinColumn(name = "hackathon_id"),
            inverseJoinColumns = @JoinColumn(name = "team_id"))
    private Set<Team> elencoTeam = new HashSet<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "hackathon_id")
    private Set<Sottomissione> sottomissioni = new HashSet<>();

    @Column(nullable = false)
    private StatoHackathon stato;

    @ManyToOne
    @JoinColumn(name = "team_vincitore_id")
    private Team teamVincitore;

    @Column(nullable = false, length = 5000)
    private String regolamento;
    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Hackathon(){}

    /**
     * Costruisce un nuovo hackathon inizializzandolo nello stato di iscrizione ({@link StatoHackathonIscrizione}).
     *
     * @param nome                 il nome identificativo dell'hackathon
     * @param luogo                il luogo in cui si svolge l'evento
     * @param inizioIscrizioni     la data di apertura delle iscrizioni
     * @param scadenzaIscrizioni   la data di chiusura delle iscrizioni
     * @param dataInizio           la data di inizio della competizione
     * @param dataFine             la data di conclusione della competizione
     * @param premioInDenaro       l'importo del premio in denaro destinato al vincitore
     * @param dimensioneMaxTeam    il numero massimo di membri consentiti per ciascun team
     * @param giudice              l'utente designato come giudice dell'evento
     * @param organizzatore        l'utente responsabile dell'organizzazione dell'evento
     * @param mentori              l'insieme iniziale dei mentori assegnati all'hackathon
     * @param regolamento          il regolamento dell'hackathon
     */
    protected Hackathon(String nome, String luogo, LocalDate inizioIscrizioni, LocalDate scadenzaIscrizioni, LocalDate dataInizio,
                        LocalDate dataFine, BigDecimal premioInDenaro, int dimensioneMaxTeam, Utente giudice,
                        Utente organizzatore, Set<Utente> mentori, String regolamento)
    {
        this.stato = new StatoHackathonIscrizione();
        this.nome = nome;
        this.luogo = luogo;
        this.inizioIscrizioni = inizioIscrizioni;
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.premioInDenaro = premioInDenaro;
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        this.giudice = giudice;
        this.organizzatore = organizzatore;
        this.mentori.addAll(mentori);
        this.regolamento = regolamento;
    }

    /**
     * Restituisce il nome dell'hackathon.
     *
     * @return il nome dell'evento
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce il luogo dell'hackathon.
     *
     * @return il luogo dell'evento
     */
    public String getLuogo() {
        return luogo;
    }

    /**
     * Restituisce la data di scadenza delle iscrizioni.
     *
     * @return la data di scadenza delle iscrizioni
     */
    public LocalDate getScadenzaIscrizioni() {
        return scadenzaIscrizioni;
    }

    /**
     * Restituisce la data di inizio dell'hackaton.
     *
     * @return la data dalla quale ha inizio l'hackaton
     */
    public LocalDate getDataInizio() {
        return dataInizio;
    }

    /**
     * Restituisce la data di fine dell'hackaton.
     *
     * @return la data di fine dell'hackaton
     */
    public LocalDate getDataFine() {
        return dataFine;
    }

    /**
     * Restituisce la somma di denaro in palio.
     *
     * @return la somma di denaro in palio
     */
    public BigDecimal getPremioInDenaro() {
        return premioInDenaro;
    }

    /**
     * Restituisce la dimensione massima del team
     *
     * @return il numero massimo di persone che possono comporre un team
     */
    public int getDimensioneMaxTeam() {
        return dimensioneMaxTeam;
    }

    /**
     * Restituisce le informazioni riguardanti il giudice dell'hackaton.
     *
     * @return l'utente con il ruolo di giudice
     */
    public Utente getGiudice() {
        return giudice;
    }

    /**
     * Restituisce le informazioni riguardanti l'organizzatore dell'hackaton.
     *
     * @return l'utente con il ruolo di organizzatore
     */
    public Utente getOrganizzatore() {
        return organizzatore;
    }

    /**
     * Restituisce una vista non modificabile dei mentori dell'hackathon.
     *
     * @return l'insieme immutabile dei mentori
     */
    public Set<Utente> getMentori() {
        return Collections.unmodifiableSet(mentori);
    }

    /**
     * Restituisce una vista non modificabile dei team iscritti all'hackathon.
     *
     * @return l'insieme immutabile dei team partecipanti
     */
    public Set<Team> getElencoTeam() {
        return Collections.unmodifiableSet(elencoTeam);
    }

    /**
     * Aggiunge un mentore all'hackathon.
     *
     * @param mentore     l'utente da aggiungere come mentore
     * @param richiedente l'utente che richiede l'operazione (deve essere l'organizzatore)
     * @throws AccessoNegatoException se il richiedente non è l'organizzatore dell'hackathon
     */
    public void aggiungiMentore(Utente mentore, Utente richiedente) {
        verificaOrganizzatore(richiedente);
        this.mentori.add(mentore);
    }

    /**
     * Rimuove un mentore dall'hackathon.
     *
     * @param mentore     l'utente da rimuovere dai mentori
     * @param richiedente l'utente che richiede l'operazione (deve essere l'organizzatore)
     * @throws AccessoNegatoException se il richiedente non è l'organizzatore dell'hackathon
     */
    public void rimuoviMentore(Utente mentore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        this.mentori.remove(mentore);
    }

    /**
     * Iscrive un team all'hackathon verificando lo stato corrente e i requisiti del team.
     *
     * @param team il team da iscrivere
     * @param oggi la data corrente usata per verificare la validità temporale dell'iscrizione
     * @throws IllegalStateException se lo stato dell'hackathon non consente iscrizioni,
     *                               se il team è già impegnato in un altro evento o supera la dimensione massima
     */
    public void iscriviTeam(Team team, LocalDate oggi)
    {
        stato.verificaIscrizione(this, oggi);
        if(team.teamImpegnato() || team.getComponenti().size() > dimensioneMaxTeam)
            throw new OperazioneNonConsentitaException("Impossibile iscrivere questo team.");
        this.elencoTeam.add(team);
        team.setHackatonInCorso(this);
    }

    /**
     * Rimuove un team dall'elenco dei partecipanti e lo libera dall'impegno.
     *
     * @param team il team da rimuovere
     * @throws IllegalArgumentException se il team non risulta iscritto a questo hackathon
     */
    public void eliminaTeam(Team team){
        if(!elencoTeam.contains(team))
            throw new IllegalArgumentException("Team non presente.");
        team.setHackatonInCorso(null);
        elencoTeam.remove(team);
        sottomissioni.removeIf(s -> s.getTeam().equals(team));
    }

    /**
     * Restituisce lo stato corrente dell'hackathon.
     *
     * @return l'oggetto {@link StatoHackathon} attuale
     */
    public StatoHackathon getStato() {
        return stato;
    }

    private void setStato(StatoHackathon stato){this.stato = stato;}

    /**
     * Restituisce la data di apertura delle iscrizioni.
     *
     * @return la data di inizio iscrizioni
     */
    public LocalDate getInizioIscrizioni() {
        return inizioIscrizioni;
    }

    /**
     * Restituisce una vista non modificabile di tutte le sottomissioni ricevute.
     *
     * @return l'insieme immutabile delle sottomissioni
     */
    public Set<Sottomissione> getSottomissioni(){return Collections.unmodifiableSet(sottomissioni);}

    /**
     * Cerca la sottomissione inviata da uno specifico team.
     *
     * @param team il team di cui cercare la sottomissione
     * @return un {@link Optional} contenente la sottomissione se presente, altrimenti vuoto
     */
    public Optional<Sottomissione> getSottomissioneDi(Team team){
        return sottomissioni.stream().filter(s -> s.getTeam().equals(team)).findFirst();
    }

    /**
     * Cerca una sottomissione tramite il suo identificativo univoco.
     *
     * @param id l'identificativo della sottomissione
     * @return un {@link Optional} contenente la sottomissione se trovata, altrimenti vuoto
     */
    public Optional<Sottomissione> getSottomissione(Long id) {
        return sottomissioni.stream().filter(s -> id.equals(s.getId())).findFirst();
    }

    /**
     * Restituisce il team proclamato vincitore dell'hackathon.
     *
     * @return il team vincitore, oppure {@code null} se non è ancora stato proclamato
     */
    public Team getTeamVincitore(){return teamVincitore;}

    /**
     * Registra una nuova sottomissione da parte di un membro di un team iscritto.
     *
     * @param membro        l'utente che effettua l'invio
     * @param sottomissione la sottomissione da registrare
     * @return la sottomissione appena aggiunta
     * @throws AccessoNegatoException se l'utente non appartiene a nessun team iscritto all'hackathon
     * @throws IllegalStateException  se lo stato dell'hackathon non permette invii o se il team ha già inviato una sottomissione
     */
    public Sottomissione inviaSottomissione(Utente membro, Sottomissione sottomissione) {
        stato.verificaSottomissioni(this);
        if (!membro.hasTeam() || !elencoTeam.contains(membro.getTeam()))
            throw new AccessoNegatoException("Solo un team iscritto può inviare una sottomissione.");
        if (getSottomissioneDi(membro.getTeam()).isPresent())
            throw new OperazioneNonConsentitaException("Il team ha già inviato una sottomissione: aggiornala.");
        sottomissioni.add(sottomissione);
        return sottomissione;
    }

    /**
     * Aggiorna i dati di una sottomissione già inviata dal team dell'utente.
     *
     * @param membro il membro del team che richiede l'aggiornamento
     * @param nome   il nuovo titolo/nome della sottomissione
     * @param link   il nuovo collegamento al progetto
     * @throws NoSuchElementException se il team dell'utente non ha ancora inviato alcuna sottomissione
     * @throws IllegalStateException  se lo stato dell'hackathon non consente modifiche alle sottomissioni
     */
    public void aggiornaSottomissione(Utente membro, String nome, String link) {
        stato.verificaSottomissioni(this);
        Sottomissione s = getSottomissioneDi(membro.getTeam())
                .orElseThrow(() -> new NoSuchElementException("Il tuo team non ha ancora inviato nulla."));
        s.aggiorna(nome, link, membro);
    }

    /**
     * Assegna una valutazione a una specifica sottomissione.
     *
     * @param richiedente     l'utente che effettua la valutazione (deve essere il giudice)
     * @param idSottomissione l'identificativo della sottomissione da valutare
     * @param valutazione     la valutazione da assegnare
     * @throws AccessoNegatoException se il richiedente non coincide con il giudice dell'hackathon
     * @throws NoSuchElementException se non esiste alcuna sottomissione con l'ID specificato
     * @throws IllegalStateException  se lo stato corrente non consente la valutazione
     */
    public void valutaSottomissione(Utente richiedente, Long idSottomissione, Valutazione valutazione){
        if(!richiedente.equals(giudice))
            throw new AccessoNegatoException("Solo il giudice può valutare una sottomissione.");
        stato.verificaValutazione(this);
        getSottomissione(idSottomissione).orElseThrow(() -> new NoSuchElementException("Sottomissione non trovata."))
                .setValutazione(valutazione);
    }

    /**
     * Proclama il team vincitore, conclude l'hackathon e libera tutti i team partecipanti.
     *
     * @param teamVincitore il team designato come vincitore
     * @param richiedente   l'utente che esegue la proclamazione (deve essere l'organizzatore)
     * @throws AccessoNegatoException   se il richiedente non è l'organizzatore
     * @throws IllegalArgumentException se il team indicato non è iscritto a questo hackathon
     * @throws IllegalStateException    se non tutte le sottomissioni sono state valutate o lo stato non consente la proclamazione
     */
    public void proclamaTeamVincitore(Team teamVincitore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        stato.verificaProclamazione(this, sottomissioniValutate());
        if(!elencoTeam.contains(teamVincitore))
            throw new IllegalArgumentException("Il team non è tra i partecipanti.");
        this.teamVincitore = teamVincitore;
        setStato(new StatoHackathonConcluso());
        liberaTuttiTeam();
    }

    /**
     * Verifica se tutte le sottomissioni ricevute hanno ricevuto una valutazione.
     *
     * @return {@code true} se tutte le sottomissioni sono state valutate, {@code false} altrimenti
     * @throws IllegalStateException se non è presente alcuna sottomissione
     */
    public boolean sottomissioniValutate(){
        if(sottomissioni.isEmpty())
            throw new OperazioneNonConsentitaException("Non sono presenti sottomissioni.");
        return sottomissioni.stream().allMatch(Sottomissione :: valutata);
    }

    /**
     * Verifica che l'utente passato sia l'organizzatore dell'hackathon.
     *
     * @param organizzatore l'utente da verificare
     * @throws AccessoNegatoException se l'utente non è l'organizzatore
     */
    public void verificaOrganizzatore(Utente organizzatore) {
        if(!this.organizzatore.equals(organizzatore))
            throw new AccessoNegatoException("Solo l'organizzatore può farlo.");
    }

    /**
     * Controlla se un utente fa parte dello staff (organizzatore, giudice o mentore).
     *
     * @param staff l'utente da controllare
     * @return {@code true} se l'utente ricopre un ruolo nello staff, {@code false} altrimenti
     */
    public boolean isStaff(Utente staff){
        return (organizzatore.equals(staff) || giudice.equals(staff) || mentori.contains(staff));
    }

    private void liberaTuttiTeam(){
        elencoTeam.forEach(t -> t.setHackatonInCorso(null));
    }

    /**
     * Aggiorna lo stato dell'hackathon in base alla data fornita, eseguendo tutte
     * le transizioni di stato necessarie fino al raggiungimento dello stato coerente con la data.
     *
     * @param oggi la data di riferimento per il calcolo delle transizioni di stato
     */
    public void aggiornaStato(LocalDate oggi) {
        StatoHackathon nuovo = stato.prossimo(this, oggi);
        while (nuovo != stato) {
            stato = nuovo;
            nuovo = stato.prossimo(this, oggi);
        }
    }

    /**
     * Verifica che l'utente appartenga allo staff dell'hackathon.
     *
     * @param u l'utente da verificare
     * @throws AccessoNegatoException se l'utente non è organizzatore, giudice o mentore
     */
    public void verificaStaff(Utente u){
        if(!isStaff(u))
            throw new AccessoNegatoException("Non fai parte dello staff di questo hackathon.");
    }

    /**
     * Verifica se nello stato attuale dell'hackathon è consentita la richiesta di supporto ai mentori.
     *
     * @throws IllegalStateException se lo stato corrente non prevede attività di supporto
     */
    public void verificaSupporto(){
        stato.verificaSupporto(this);
    }

    /**
     * Verifica che l'utente sia uno dei mentori assegnati a questo hackathon.
     *
     * @param mentore l'utente da verificare
     * @throws AccessoNegatoException se l'utente non è presente nell'elenco dei mentori
     */
    public void verificaMentore(Utente mentore){
        if(!mentori.contains(mentore))
            throw new AccessoNegatoException("Non risulti essere mentore di questo hackathon");
    }

    /**
     * restituisce il regolamento dell'hackathon.
     *
     * @return il regolamento di questo hackathon.
     */
    public String getRegolamento(){
        return regolamento;
    }
}
