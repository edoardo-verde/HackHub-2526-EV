package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.repository.TeamRepository;

import java.util.Set;

public class SegnalazioneService implements ISegnalazioneService {
    private final SegnalazioneRepository segnalazioneRepository;
    private final TeamRepository teamRepository;
    private final HackatonRepository hackatonRepository;

    public SegnalazioneService(SegnalazioneRepository segnalazioneRepository, TeamRepository teamRepository,
                               HackatonRepository hackatonRepository){
        this.segnalazioneRepository = segnalazioneRepository;
        this.teamRepository = teamRepository;
        this.hackatonRepository = hackatonRepository;
    }

    public void segnala(NuovaSegnalazioneDto dto, Utente richiedente){
        segnalazioneRepository.addElement(new Segnalazione(teamRepository.getById(dto.idTeam()), richiedente,
                dto.descrizione()));
    }

    public void accettaSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.getById(idSegnalazione).accetta(richiedente);
    }

    public void respingiSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.getById(idSegnalazione).respingi(richiedente);
    }

    public Set<Segnalazione> getSegnalazioni(Long idHackathon, Utente organizzatore) {
        hackatonRepository.getById(idHackathon).verificaOrganizzatore(organizzatore);
        return segnalazioneRepository.getByHackathon(hackatonRepository.getById(idHackathon));
    }

}
