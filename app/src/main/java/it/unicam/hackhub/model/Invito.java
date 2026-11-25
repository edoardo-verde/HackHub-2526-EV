package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.time.LocalDateTime;

public class Invito extends Entita{
    private Utente mittente;
    private Utente invitato;
    private Team team;
    private StatoInvito stato;
    private LocalDateTime dataInvio;

    public Invito(Utente mittente, Utente invitato, Team team){
        if(!mittente.getTeam().equals(team))
            throw new AccessoNegatoException("");
        this.mittente = mittente;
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

    private void setStato(StatoInvito stato) {
        this.stato = stato;
    }

    public void accettaInvito(Utente richiedente){
        verificaPendente();
        verificaRichiedente(richiedente);
        if(invitato.hasTeam())
            throw new IllegalStateException("L'utente fa già parte di un team.");
        team.aggiungiUtente(invitato);
        setStato(StatoInvito.ACCETTATO);
    }

    public void rifiutaInvito(Utente richiedente){
        verificaPendente();
        verificaRichiedente(richiedente);
        setStato(StatoInvito.RIFIUTATO);
    }

    private void verificaRichiedente(Utente richiedente){
        if(!richiedente.equals(invitato))
            throw new AccessoNegatoException("Solo il destinatario può rispondere all'invito.");
    }

    private void verificaPendente() {
        if (stato != StatoInvito.PENDENTE)
            throw new IllegalStateException("Invito già gestito");
    }
}
