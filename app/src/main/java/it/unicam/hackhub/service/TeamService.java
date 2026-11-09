package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.persistence.TeamRepository;

public class TeamService implements ITeamService{
    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public void creaTeam(Team nuovoTeam){
        if(teamRepository.getTeams().stream().noneMatch(team -> team.getNome().equals(nuovoTeam.getNome()))){
            teamRepository.aggiungiTeam(nuovoTeam);
        }
    }
    public boolean abbandonaTeam(Utente utente){
        if(utente.hasTeam() && !utente.getTeam().teamImpegnato()){
            teamRepository.getTeams()
                    .stream().filter(team -> team.equals(utente.getTeam())).findFirst()
                    .ifPresent(team -> {team.eliminaUtente(utente);});
            utente.setTeam(null);
            return true;
        }
        return false;
    };
    public void cambioTeam(Utente utente, Team nuovoTeam){
        if(abbandonaTeam(utente))
            nuovoTeam.aggiungiUtente(utente);
    };

    public Team getTeam(long id){
        return teamRepository.getTeams().stream().filter(team -> team.getId() == id).findFirst().orElse(null);
    };
    public Team getTeamOf(Utente utente){
        return teamRepository.getTeams().stream().filter(team -> team.getComponenti().contains(utente)).findFirst().orElse(null);
    };

}
