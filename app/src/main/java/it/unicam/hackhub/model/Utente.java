package it.unicam.hackhub.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Utente extends Entita{

    @Column(nullable = false)
    private String nomeCognome;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    protected Utente(){}

    public Utente(String nomeCognome, String username, String email, String password) {
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public String getNomeCognome() {return nomeCognome;}

    public String getUsername() {return username;}

    public String getEmail() {return email;}

    public String getPassword() {return password;}
    public void cambiaPassword(String vecchia, String nuova) {
        if (!password.equals(vecchia))
            throw new IllegalArgumentException("Password attuale errata.");
        if (nuova == null || nuova.isBlank())
            throw new IllegalArgumentException("La nuova password non può essere vuota.");
        if (nuova.equals(vecchia))
            throw new IllegalArgumentException("La nuova password deve essere diversa da quella attuale.");
        this.password = nuova;
    }

    public boolean verificaPassword(String password){
        return this.password.equals(password);
    }

    public Team getTeam() {
        if(team == null)
            throw new IllegalStateException("L'utente non fa parte di alcun team.");
        return team;
    }

    public void setTeam(Team team) {this.team = team;}
    public boolean hasTeam(){
        return team!=null;
    }
}
