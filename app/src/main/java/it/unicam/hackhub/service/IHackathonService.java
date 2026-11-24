package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoHackathonDto;
import it.unicam.hackhub.model.Hackathon.Hackathon;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.Set;

public interface IHackathonService {
    Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore);
    void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore);
    void proclamaVincitore(long idHackathon, Utente richiedente, long idTeam);
    void iscriviTeam(long idHackathon, Team team, Utente richiedente);
    Set<Hackathon> elencaTutti();
    Set<Hackathon> elencaPerStato(StatoHackathon statoHackathon);
    Hackathon getHackathon(Long id);
    Hackathon getHackathonDelTeam(Team team);
    Set<Hackathon> getHackathonDoveStaff(Utente utente);
}
