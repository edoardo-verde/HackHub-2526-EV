package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.repository.UtenteRepository;

import java.util.NoSuchElementException;

public class TeamService implements ITeamService{
    private final TeamRepository teamRepository;
    private final UtenteRepository utenteRepository;

    public TeamService(TeamRepository teamRepository, UtenteRepository utenteRepository) {
        this.teamRepository = teamRepository;
        this.utenteRepository = utenteRepository;
    }

    public void creaTeam(NuovoTeamDto nuovoTeamDto, Utente richiedente){
        if(teamRepository.getByName(nuovoTeamDto.nome()).isPresent())
            throw new IllegalArgumentException("Team già esistente");
        teamRepository.addElement(new Team(nuovoTeamDto.nome(), richiedente));
    }

    public void aggiungiMembro(String username, Utente richiedente){
        richiedente.getTeam().aggiungiUtente(utenteRepository.getUtenteByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("Utente non trovato.")));

    }

    public void abbandonaTeam(Utente utente) {
        if (!utente.hasTeam())
            throw new IllegalStateException("L'utente non appartiene ad alcun team.");
        utente.getTeam().eliminaUtente(utente);
    }

}
