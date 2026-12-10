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
        if(teamRepository.getByName(nuovoTeamDto.nome()).isPresent())
            throw new IllegalArgumentException("Team già esistente");
        teamRepository.addElement(new Team(nuovoTeamDto.nome(), utenteRepository.getById(nuovoTeamDto.idUtente())));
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
