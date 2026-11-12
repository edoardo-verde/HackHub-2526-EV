package it.unicam.hackhub.model;

import it.unicam.hackhub.model.stato.StatoInvito;

import java.time.LocalDateTime;

public class Invito {
    private long id;
    private Utente invitato;
    private Team team;
    private StatoInvito stato;
    private LocalDateTime dataInvio;

    public Invito(Utente invitato, Team team){
        //TODO metodo per generare id
        this.invitato = invitato;
        this.team = team;
        this.stato = StatoInvito.PENDENTE;
        this.dataInvio = LocalDateTime.now();
    }

    public long getId() {
        return id;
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

    public void rispondiInvito(StatoInvito risposta) throws Exception {
        verificaPendente();
        setStato(risposta);
        if(risposta == StatoInvito.ACCETTATO)
            team.aggiungiUtente(invitato);
    }

    public void verificaPendente() throws Exception {
        if (stato != StatoInvito.PENDENTE)
            throw new Exception("Invito già gestito");
    }
}
