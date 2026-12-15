package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.stato.StatoInvito;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Invito extends Entita{

    @ManyToOne(optional = false)
    @JoinColumn(name = "mittente_id")
    private Utente mittente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "invitato_id")
    private Utente invitato;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_id")
    private Team team;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoInvito stato;

    @Column(nullable = false)
    private LocalDateTime dataInvio;

    protected Invito(){}

    public Invito(Utente mittente, Utente invitato){
        if(!mittente.hasTeam())
            throw new IllegalStateException("Nessun team in cui invitare il destinatario.");
        this.mittente = mittente;
        this.invitato = invitato;
        this.team = mittente.getTeam();
        this.stato = StatoInvito.PENDENTE;
        this.dataInvio = LocalDateTime.now();
    }

    public Utente getInvitato() {
        return invitato;
    }

    public Utente getMittente() {return mittente;}

    public Team getTeam() {
        return team;
    }

    public StatoInvito getStato() {
        return stato;
    }

    public LocalDateTime getDataInvio(){return dataInvio;}

    private void setStato(StatoInvito stato) {
        this.stato = stato;
    }

    public void accettaInvito(Utente richiedente){
        verificaRichiedente(richiedente);
        verificaPendente();
        if(invitato.hasTeam())
            throw new IllegalStateException("L'utente fa già parte di un team.");
        team.aggiungiUtente(invitato);
        setStato(StatoInvito.ACCETTATO);
    }

    public void rifiutaInvito(Utente richiedente){
        verificaRichiedente(richiedente);
        verificaPendente();
        setStato(StatoInvito.RIFIUTATO);
    }

    public boolean isDestinatario(Utente utente){
        return utente.equals(this.invitato);
    }

    private void verificaRichiedente(Utente richiedente){
        if(!isDestinatario(richiedente))
            throw new AccessoNegatoException("Solo il destinatario può rispondere all'invito.");
    }

    private void verificaPendente() {
        if (stato != StatoInvito.PENDENTE)
            throw new IllegalStateException("Invito già gestito");
    }
}
