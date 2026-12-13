package it.unicam.hackhub.model.stato;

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

    public abstract StatoHackathon prossimo(Hackathon hackathon, LocalDate oggi);

    private void nonConsentito(String azione){
        throw new IllegalStateException("Impossibile " + azione + " nello stato: " + nome);
    }

}
