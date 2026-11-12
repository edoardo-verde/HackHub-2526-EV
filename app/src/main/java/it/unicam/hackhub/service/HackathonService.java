package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovoHackathonDto;
import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;

import java.util.List;

public class HackathonService implements IHackathonService{

    @Override
    public Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore) {
        return null;
    }

    @Override
    public void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore) {

    }

    @Override
    public void proclamaVincitore(long idHackathon, Utente richiedente, long idTeam) {

    }

    @Override
    public void iscriviTeam(long idHackathon, Utente richiedente) {

    }

    @Override
    public List<Hackathon> elencaTutti() {
        return List.of();
    }

    @Override
    public List<Hackathon> elencaPerStato(StatoHackathon statoHackathon) {
        return List.of();
    }

    @Override
    public Hackathon getHackathon(Long id) {
        return null;
    }

    @Override
    public List<Hackathon> getHackathonDelTeam(Team team) {
        return List.of();
    }

    @Override
    public List<Hackathon> getHackathonDoveStaff(Utente utente) {
        return List.of();
    }
}
