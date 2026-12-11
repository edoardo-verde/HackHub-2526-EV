package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

public interface ITeamService {
    void creaTeam(NuovoTeamDto nuovoTeamDto, Utente membro);
    void aggiungiMembro(String username, Utente richiedente);
    void abbandonaTeam(Utente utente);
}
