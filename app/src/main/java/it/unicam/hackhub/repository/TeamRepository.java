package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Team;

import java.util.List;

public class TeamRepository {
    private List<Team> teams;

    public TeamRepository(List<Team> teams){
        this.teams = teams;
    }

    public void save(){
        //TODO metodo per salvare lista in DB
    }

    public void aggiungiTeam(Team team){
        teams.add(team);
    }

    public List<Team> getTeams(){
        return teams;
    }

}
