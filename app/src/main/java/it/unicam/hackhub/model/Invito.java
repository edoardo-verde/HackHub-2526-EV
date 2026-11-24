package it.unicam.hackhub.model;

import it.unicam.hackhub.model.stato.StatoInvito;

import java.time.LocalDateTime;

public class Invito extends Entita{
    private Utente invitato;
    private Team team;
    private StatoInvito stato;
    private LocalDateTime dataInvio;

    public Invito(Utente invitato, Team team){
        this.invitato = invitato;
        this.team = team;
        this.stato = StatoInvito.PENDENTE;
        this.dataInvio = LocalDateTime.now();
    }

    public Utente getInvitato() {
        return invitato;
    }

    public Team getTeam() {
        return team;
    }

    public StatoInvito getStato() {
        return stato;
    }

    public void setStato(StatoInvito stato) {
        this.stato = stato;
    }

    public void rispondiInvito(StatoInvito risposta) {
        verificaPendente();
        setStato(risposta);
        if(risposta == StatoInvito.ACCETTATO)
            team.aggiungiUtente(invitato);
    }

    public void verificaPendente() {
        if (stato != StatoInvito.PENDENTE)
            throw new IllegalStateException("Invito già gestito");
    }
}
