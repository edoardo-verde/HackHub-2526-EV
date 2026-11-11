package it.unicam.hackhub.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Hackathon {
    private String nome, luogo;
    private LocalDate inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine;
    private double premioInDenaro;
    protected int dimensioneMaxTeam;
    private Utente giudice, organizzatore;
    private List<Utente> mentori;
    private List<Team> elencoTeam;
    private long idHackathon;
    private StatoHackathon stato;
    private final LocalDate dataAttuale = LocalDate.now();


    public Hackathon(String nome, String luogo, LocalDate inizioIscrizioni, LocalDate scadenzaIscrizioni, LocalDate dataInizio, LocalDate dataFine, double premioInDenaro, int dimensioneMaxTeam, Utente giudice, Utente organizzatore)
    {
        //TODO metodo per generare id
        this.stato = StatoHackathon.ISCRIZIONE;
        this.nome = nome;
        this.luogo = luogo;
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.premioInDenaro = premioInDenaro;
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        this.giudice = giudice;
        this.organizzatore = organizzatore;
        this.mentori = new ArrayList<>();
        this.elencoTeam = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLuogo() {
        return luogo;
    }

    public void setLuogo(String luogo) {
        this.luogo = luogo;
    }

    public LocalDate getScadenzaIscrizioni() {
        return scadenzaIscrizioni;
    }

    public void setScadenzaIscrizioni(LocalDate scadenzaIscrizioni) {
        this.scadenzaIscrizioni = scadenzaIscrizioni;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public double getPremioInDenaro() {
        return premioInDenaro;
    }

    public void setPremioInDenaro(double premioInDenaro) {
        this.premioInDenaro = premioInDenaro;
    }

    public int getDimensioneMaxTeam() {
        return dimensioneMaxTeam;
    }

    public void setDimensioneMaxTeam(int dimensioneMaxTeam) {
        this.dimensioneMaxTeam = dimensioneMaxTeam;
    }

    public Utente getGiudice() {
        return giudice;
    }

    public void setGiudice(Utente giudice) {
        this.giudice = giudice;
    }

    public Utente getOrganizzatore() {
        return organizzatore;
    }

    public void setOrganizzatore(Utente organizzatore) {
        this.organizzatore = organizzatore;
    }

    public List<Utente> getMentori() {
        return mentori;
    }

    public void setMentori(List<Utente> mentori) {
        this.mentori = mentori;
    }

    public List<Team> getElencoTeam() {
        return elencoTeam;
    }

    public void setElencoTeam(List<Team> elencoTeam) {
        this.elencoTeam = elencoTeam;
    }

    public long getIdHackathon() {
        return idHackathon;
    }

    public void aggiungiMentore(Utente mentore)
    {
        this.mentori.add(mentore);
    }

    public void iscriviTeam(Team team)
    {
        this.elencoTeam.add(team);
    }

    public StatoHackathon getStato() {
        return stato;
    }

    public LocalDate getInizioIscrizioni() {
        return inizioIscrizioni;
    }

    public void setInizioIscrizioni(LocalDate inizioIscrizioni) {
        this.inizioIscrizioni = inizioIscrizioni;
    }

    public void setStato(StatoHackathon stato) {
        if(dataAttuale.isAfter(dataInizio) && dataAttuale.isBefore(dataFine))
        {
            this.stato = StatoHackathon.CORSO;
        } else if (dataAttuale.isAfter(dataFine))
        {
            this.stato = StatoHackathon.CONCLUSO;
        } else if (dataAttuale.isBefore(dataInizio))
        {
            this.stato = StatoHackathon.ISCRIZIONE;
        } else
        {
            this.stato = StatoHackathon.VALUTAZIONE;
        }
    }
}
