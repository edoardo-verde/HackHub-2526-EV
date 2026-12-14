package it.unicam.hackhub.model.hackathon;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.*;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.model.stato.StatoHackathonConcluso;
import it.unicam.hackhub.model.stato.StatoHackathonIscrizione;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDate;

@Entity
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

    protected Hackathon(){}

    protected Hackathon(String nome, String luogo, LocalDate inizioIscrizioni, LocalDate scadenzaIscrizioni, LocalDate dataInizio,
                        LocalDate dataFine, BigDecimal premioInDenaro, int dimensioneMaxTeam, Utente giudice,
                        Utente organizzatore, Set<Utente> mentori)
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
    }

    public String getNome() {
        return nome;
    }

    public String getLuogo() {
        return luogo;
    }

    public LocalDate getScadenzaIscrizioni() {
        return scadenzaIscrizioni;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public BigDecimal getPremioInDenaro() {
        return premioInDenaro;
    }

    public int getDimensioneMaxTeam() {
        return dimensioneMaxTeam;
    }

    public Utente getGiudice() {
        return giudice;
    }

    public Utente getOrganizzatore() {
        return organizzatore;
    }

    public Set<Utente> getMentori() {
        return Collections.unmodifiableSet(mentori);
    }

    public Set<Team> getElencoTeam() {
        return Collections.unmodifiableSet(elencoTeam);
    }

    public void aggiungiMentore(Utente mentore, Utente richiedente) {
        verificaOrganizzatore(richiedente);
        this.mentori.add(mentore);
    }

    public void rimuoviMentore(Utente mentore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        this.mentori.remove(mentore);
    }

    public void iscriviTeam(Team team, LocalDate oggi)
    {
        stato.verificaIscrizione(this, oggi);
        if(team.teamImpegnato() || team.getComponenti().size() > dimensioneMaxTeam)
            throw new IllegalStateException("Impossibile iscrivere questo team.");
        this.elencoTeam.add(team);
        team.setHackatonInCorso(this);
    }

    public void eliminaTeam(Team team){
        if(!elencoTeam.contains(team))
            throw new IllegalArgumentException("Team non presente.");
        team.setHackatonInCorso(null);
        elencoTeam.remove(team);
    }

    public StatoHackathon getStato() {
        return stato;
    }

    private void setStato(StatoHackathon stato){this.stato = stato;}

    public LocalDate getInizioIscrizioni() {
        return inizioIscrizioni;
    }

    public Set<Sottomissione> getSottomissioni(){return Collections.unmodifiableSet(sottomissioni);}

    public Optional<Sottomissione> getSottomissioneDi(Team team){
        return sottomissioni.stream().filter(s -> s.getTeam().equals(team)).findFirst();
    }

    public Optional<Sottomissione> getSottomissione(Long id) {
        return sottomissioni.stream().filter(s -> id.equals(s.getId())).findFirst();
    }

    public Team getTeamVincitore(){return teamVincitore;}

    public Sottomissione inviaSottomissione(Utente membro, Sottomissione sottomissione) {
        stato.verificaSottomissioni(this);
        if (!membro.hasTeam() || !elencoTeam.contains(membro.getTeam()))
            throw new AccessoNegatoException("Solo un team iscritto può inviare una sottomissione.");
        if (getSottomissioneDi(membro.getTeam()).isPresent())
            throw new IllegalStateException("Il team ha già inviato una sottomissione: aggiornala.");
        sottomissioni.add(sottomissione);
        return sottomissione;
    }

    public void aggiornaSottomissione(Utente membro, String nome, String link) {
        stato.verificaSottomissioni(this);
        Sottomissione s = getSottomissioneDi(membro.getTeam())
                .orElseThrow(() -> new NoSuchElementException("Il tuo team non ha ancora inviato nulla."));
        s.aggiorna(nome, link, membro);
    }

    public void valutaSottomissione(Utente richiedente, Long idSottomissione, Valutazione valutazione){
        if(!richiedente.equals(giudice))
            throw new AccessoNegatoException("Solo il giudice può valutare una sottomissione.");
        stato.verificaValutazione(this);
        getSottomissione(idSottomissione).orElseThrow(() -> new NoSuchElementException("Sottomissione non trovata."))
                .setValutazione(valutazione);
    }

    public void proclamaTeamVincitore(Team teamVincitore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        stato.verificaProclamazione(this, sottomissioniValutate());
        if(!elencoTeam.contains(teamVincitore))
            throw new IllegalArgumentException("Il team non è tra i partecipanti.");
        this.teamVincitore = teamVincitore;
        setStato(new StatoHackathonConcluso());
        liberaTuttiTeam();
    }

    public boolean sottomissioniValutate(){
        if(sottomissioni.isEmpty())
            throw new IllegalStateException("Non sono presenti sottomissioni.");
        return sottomissioni.stream().allMatch(Sottomissione :: valutata);
    }

    public void verificaOrganizzatore(Utente organizzatore) {
        if(!this.organizzatore.equals(organizzatore))
            throw new AccessoNegatoException("Solo l'organizzatore può farlo.");
    }

    public boolean isStaff(Utente staff){
        return (organizzatore.equals(staff) || giudice.equals(staff) || mentori.contains(staff));
    }

    private void liberaTuttiTeam(){
        elencoTeam.forEach(t -> t.setHackatonInCorso(null));
    }

    public void aggiornaStato(LocalDate oggi) {
        StatoHackathon nuovo = stato.prossimo(this, oggi);
        while (nuovo != stato) {
            stato = nuovo;
            nuovo = stato.prossimo(this, oggi);
        }
    }

    public void verificaStaff(Utente u){
        if(!isStaff(u))
            throw new AccessoNegatoException("Non fai parte dello staff di questo hackathon.");
    }

    public void verificaSupporto(){
        stato.verificaSupporto(this);
    }

    public void verificaMentore(Utente mentore){
        if(!mentori.contains(mentore))
            throw new AccessoNegatoException("Non risulti essere mentore di questo hackathon");
    }
}
