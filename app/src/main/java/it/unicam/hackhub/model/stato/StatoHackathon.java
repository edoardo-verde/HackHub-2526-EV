package it.unicam.hackhub.model.stato;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.time.LocalDate;

public abstract class StatoHackathon {
    private final String nome;

    public StatoHackathon(String nome){
        this.nome = nome;
    }

    public void verificaIscrizione(Hackathon hackathon, LocalDate oggi){
        nonConsentito("iscrivere un team");
    }

    public void verificaSottomissioni(Hackathon hackathon){
        nonConsentito("inviare o aggiornare una sottomissione");
    }

    public void verificaValutazione(Hackathon hackathon){
        nonConsentito("valutare una sottomissione");
    }

    public void verificaProclamazione(Hackathon hackathon, boolean tutteValutate){
        nonConsentito("proclamare il vincitore");
    }

    public void verificaSupporto(Hackathon hackathon){nonConsentito("richiedere supporto");}

    public String getNome(){
        return nome;
    }

    public abstract String getCodice();

    public static StatoHackathon daCodice(String codice) {
        return switch (codice.toUpperCase()) {
            case "IN_ISCRIZIONE" -> new StatoHackathonIscrizione();
            case "IN_CORSO" -> new StatoHackathonCorso();
            case "IN_VALUTAZIONE" -> new StatoHackathonValutazione();
            case "CONCLUSO" -> new StatoHackathonConcluso();
            default -> throw new IllegalArgumentException("Stato sconosciuto: " + codice);
        };
    }

    public abstract StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi);

    private void nonConsentito(String azione){
        throw new OperazioneNonConsentitaException("Impossibile " + azione + " nello stato: " + nome);
    }

}
