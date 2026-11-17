package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

public interface ITeamService {
    void creaTeam(Team team);
    boolean abbandonaTeam(Utente utente);
    void cambioTeam(Utente utente, Team nuovoTeam);

    Team getTeam(long id) throws Exception;
    Team getTeamOf(Utente utente);


}
