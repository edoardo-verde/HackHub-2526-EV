package it.unicam.hackhub.builder;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Utente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HackathonBuilder {
    private String nome, luogo;
    private LocalDate inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine;
    private double premioInDenaro;
    private int dimensioneMaxTeam;
    private Utente giudice, organizzatore;
    private Set<Utente> mentori;

    public HackathonBuilder(){
        this.mentori = new HashSet<>();
    }

    public HackathonBuilder setNome(String nome){
        this.nome = nome;
        return this;
    }

    public HackathonBuilder setLuogo(String luogo){
        this.luogo = luogo;
        return this;
    }

    public HackathonBuilder setInizioIscrizioni(LocalDate inizioIscrizioni){
        this.inizioIscrizioni = inizioIscrizioni;
        return this;
    }

    public HackathonBuilder setScadenzaIscrizioni(LocalDate scadenzaIscrizioni){
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        return this;
    }

    public HackathonBuilder setDataInizio(LocalDate dataInizio){
        this.dataInizio = dataInizio;
        return this;
    }

    public HackathonBuilder setDataFine(LocalDate dataFine){
        this.dataFine = dataFine;
        return this;
    }

    public HackathonBuilder setPremioInDenaro(double premioInDenaro){
        this.premioInDenaro = premioInDenaro;
        return this;
    }

    public HackathonBuilder setDimensioneMaxTeam(int dimensioneMaxTeam){
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        return this;
    }

    public HackathonBuilder setGiudice(Utente giudice){
        this.giudice = giudice;
        return this;
    }

    public HackathonBuilder setOrganizzatore(Utente organizzatore){
        this.organizzatore = organizzatore;
        return this;
    }

    public HackathonBuilder addMentore(Utente mentore){
        this.mentori.add(mentore);
        return this;
    }

    public Hackathon build() throws Exception {
        valida();
        return new Hackathon(
                nome, luogo, inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine, premioInDenaro,
                dimensioneMaxTeam, giudice, organizzatore, mentori);
    }

    private void valida() throws Exception {
        richiedi(nome == null || nome.isBlank(), "Nome obbligatorio.");
        richiedi(luogo == null || luogo.isBlank(), "Luogo obbligatorio.");
        richiedi(inizioIscrizioni == null || scadenzaIscrizioni == null || dataInizio == null || dataFine == null,
                "Date obbligatorie.");
        richiedi(inizioIscrizioni.isAfter(scadenzaIscrizioni) || scadenzaIscrizioni.isAfter(dataInizio),
                "La data di inizio delle iscrizioni deve essere precedente alla data di scadenza.");
        richiedi(dataInizio.isAfter(dataFine), "La data di inizio deve essere precedente alla data di fine.");
        richiedi(premioInDenaro <= 0, "Il valore del premio deve essere maggiore di 0.");
        richiedi(dimensioneMaxTeam <= 0, "La dimensione del team deve essere maggiore di 0.");
        richiedi(giudice == null, "Giudice obbligatorio.");
        richiedi(organizzatore == null, "Organizzatore obbligatorio.");
        richiedi(mentori.contains(giudice), "Il giudice non può essere un mentore.");
        richiedi(mentori.isEmpty(), "Obbligatorio assegnare almeno un mentore.");
    }

    private void richiedi(boolean condizione, String messaggio) throws Exception {
        if(condizione){
            throw new Exception(messaggio);
        }
    }

}
