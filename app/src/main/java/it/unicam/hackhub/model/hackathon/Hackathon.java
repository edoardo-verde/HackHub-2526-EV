package it.unicam.hackhub.model.hackathon;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.model.stato.StatoHackathonIscrizione;

import java.util.HashSet;
import java.time.LocalDate;
import java.util.Set;

public class Hackathon extends Entita {
    private String nome, luogo;
    private LocalDate inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine;
    private double premioInDenaro;
    protected int dimensioneMaxTeam;
    private Utente giudice, organizzatore;
    private Set<Utente> mentori;
    private Set<Team> elencoTeam;
    private Set<Sottomissione> sottomissioni;
    private StatoHackathon stato;
    private Team teamVincitore;


    protected Hackathon(String nome, String luogo, LocalDate scadenzaIscrizioni, LocalDate dataInizio,
                        LocalDate dataFine, double premioInDenaro, int dimensioneMaxTeam, Utente giudice,
                        Utente organizzatore, Set<Utente> mentori)
    {
        this.stato = new StatoHackathonIscrizione();
        this.nome = nome;
        this.luogo = luogo;
        this.inizioIscrizioni = LocalDate.now();
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.premioInDenaro = premioInDenaro;
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        this.giudice = giudice;
        this.organizzatore = organizzatore;
        this.mentori = mentori;
        this.elencoTeam = new HashSet<>();
        this.sottomissioni = new HashSet<>();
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

    public double getPremioInDenaro() {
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
        return mentori;
    }

    public Set<Team> getElencoTeam() {
        return elencoTeam;
    }

    public void aggiungiMentore(Utente mentore, Utente richiedente) {
        verificaOrganizzatore(richiedente);
        this.mentori.add(mentore);
    }

    public void rimuoviMentore(Utente mentore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        this.mentori.remove(mentore);
    }

    public void iscriviTeam(Team team, Utente richiedente)
    {
        stato.verificaIscrizione(this);
        if(!team.getComponenti().contains(richiedente))
            throw new AccessoNegatoException("Solo un componente del team può iscriverlo a un hackathon.");
        if(team.teamImpegnato() || team.getComponenti().size() > dimensioneMaxTeam)
            throw new IllegalStateException("Impossibile iscrivere questo team.");
        this.elencoTeam.add(team);
        team.setHackatonInCorso(this);
    }

    public boolean eliminaTeam(Team team){ return elencoTeam.remove(team); }

    public StatoHackathon getStato() {
        return stato;
    }

    private void setStato(StatoHackathon stato){this.stato = stato;}

    public LocalDate getInizioIscrizioni() {
        return inizioIscrizioni;
    }

    public Set<Sottomissione> getSottomissioni(){return sottomissioni;}

    public Team getTeamVincitore(){return teamVincitore;}

    public void addSottomissione(Sottomissione sottomissione, Utente richiedente){
        stato.verificaSottomissioni(this);
        if(!isStaff(richiedente))
            throw new AccessoNegatoException("Solo lo staff può aggiungere una sottomissione.");
        sottomissioni.add(sottomissione);
    }

    public void setTeamVincitore(Team teamVincitore, Utente richiedente){
        verificaOrganizzatore(richiedente);
        stato.verificaProclamazione(this, sottomissioniValutate());
        if(!elencoTeam.contains(teamVincitore))
            throw new IllegalArgumentException("Il team non è tra i partecipanti.");
        this.teamVincitore = teamVincitore;
        aggiornaStato();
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

    private void aggiornaStato() {
        StatoHackathon nuovo = stato.prossimo(this);
        while (nuovo != stato) {
            stato = nuovo;
            nuovo = stato.prossimo(this);
        }
    }
}
