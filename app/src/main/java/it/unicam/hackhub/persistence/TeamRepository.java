package it.unicam.hackhub.persistence;

import it.unicam.hackhub.model.Team;

import java.util.List;

public class TeamRepository {
    private List<Team> teams;

    public TeamRepository(List<Team> teams){
        this.teams = teams;
    }

    public void aggiungiTeam(Team team){
        teams.add(team);
    }

    public List<Team> getTeams(){
        return teams;
    }

    //TODO Metodo per caricare lista da database
}
