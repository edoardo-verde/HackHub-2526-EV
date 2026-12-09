package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.repository.UtenteRepository;

public class TeamService implements ITeamService{
    private final TeamRepository teamRepository;
    private final UtenteRepository utenteRepository;

    public TeamService(TeamRepository teamRepository, UtenteRepository utenteRepository) {
        this.teamRepository = teamRepository;
        this.utenteRepository = utenteRepository;
    }

    public void creaTeam(NuovoTeamDto nuovoTeamDto){
        Team nuovoTeam = new Team(nuovoTeamDto.nome(), utenteRepository.getById(nuovoTeamDto.idUtente()));
        if(teamRepository.getAll().stream().anyMatch(team -> team.getNome().equals(nuovoTeam.getNome())))
            throw new IllegalArgumentException("Team già esistente");
        teamRepository.addElement(nuovoTeam);
    }
    public boolean abbandonaTeam(Utente utente){
        if(utente.hasTeam() && !utente.getTeam().teamImpegnato()){
            teamRepository.getAll()
                    .stream().filter(team -> team.equals(utente.getTeam())).findFirst()
                    .ifPresent(team -> {team.eliminaUtente(utente);});
            utente.setTeam(null);
            return true;
        }
        return false;
    };

}
