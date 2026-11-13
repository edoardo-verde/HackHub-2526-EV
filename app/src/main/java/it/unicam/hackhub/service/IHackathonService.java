package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoHackathonDto;
import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.List;

public interface IHackathonService {
    Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore) throws Exception;
    void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore) throws Exception;
    void proclamaVincitore(long idHackathon, Utente richiedente, long idTeam);
    void iscriviTeam(long idHackathon, Utente richiedente);
    List<Hackathon> elencaTutti();
    List<Hackathon> elencaPerStato(StatoHackathon statoHackathon);
    Hackathon getHackathon(Long id) throws Exception;
    Hackathon getHackathonDelTeam(Team team);
    List<Hackathon> getHackathonDoveStaff(Utente utente);
}
