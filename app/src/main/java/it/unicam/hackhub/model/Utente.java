package it.unicam.hackhub.model;

public class Utente extends Entita{
    private String nomeCognome, username, email, password;
    private Team team;

    public Utente(String nomeCognome, String username, String email, String password) {
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public Utente(String nomeCognome, String username, String email, String password, Team team) {
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
        this.team = team;
    }

    public String getNomeCognome() {return nomeCognome;}
    public void setNomeCognome(String nomeCognome) {this.nomeCognome = nomeCognome;}

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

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
