package it.unicam.hackhub.model;

public class Invito {
    private long id;
    private Utente invitato;
    private Team team;
    private StatoInvito stato;

    public Invito(Utente invitato, Team team){
        //TODO metodo per generare id
        this.invitato = invitato;
        this.team = team;
        this.stato = StatoInvito.PENDENTE;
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

    public boolean accettaInvito(){

    }
}
