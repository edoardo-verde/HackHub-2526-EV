package it.unicam.hackhub.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hackathon {
    private String nome, luogo;
    private Date scadenzaIscrizioni, dataInizio, dataFine;
    private double premioInDenaro;
    private int dimensioneMaxTeam, idHackathon;
    private Utente giudice, organizzatore, visitatore;
    private List<Utente> mentori;
    private List<Team> elencoTeam;

    public Hackathon(String nome, String luogo, Date scadenzaIscrizioni, Date dataInizio, Date dataFine, double premioInDenaro, int dimensioneMaxTeam, Utente giudice, Utente organizzatore, Utente visitatore)
    {
        this.idHackathon = idHackathon;
        this.nome = nome;
        this.luogo = luogo;
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.premioInDenaro = premioInDenaro;
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        this.giudice = giudice;
        this.organizzatore = organizzatore;
        this.visitatore = visitatore;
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

    public Date getScadenzaIscrizioni() {
        return scadenzaIscrizioni;
    }

    public void setScadenzaIscrizioni(Date scadenzaIscrizioni) {
        this.scadenzaIscrizioni = scadenzaIscrizioni;
    }

    public Date getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(Date dataInizio) {
        this.dataInizio = dataInizio;
    }

    public Date getDataFine() {
        return dataFine;
    }

    public void setDataFine(Date dataFine) {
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

    public Utente getVisitatore() {
        return visitatore;
    }

    public void setVisitatore(Utente visitatore) {
        this.visitatore = visitatore;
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

    public int getIdHackathon() {
        return idHackathon;
    }

    public void setIdHackathon(int idHackathon) {
        this.idHackathon = idHackathon;
    }

    public void aggiungiMentore(Utente mentore)
    {
        this.mentori.add(mentore);
    }

    public void iscriviTeam(Team team)
    {
        this.elencoTeam.add(team);
    }

}
