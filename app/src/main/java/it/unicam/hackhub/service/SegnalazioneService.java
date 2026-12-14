package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.repository.TeamRepository;

import java.util.Objects;
import java.util.Set;

public class SegnalazioneService {
    private final SegnalazioneRepository segnalazioneRepository;
    private final TeamRepository teamRepository;
    private final HackathonRepository hackathonRepository;

    public SegnalazioneService(SegnalazioneRepository segnalazioneRepository, TeamRepository teamRepository,
                               HackathonRepository hackathonRepository){
        this.segnalazioneRepository = Objects.requireNonNull(segnalazioneRepository);
        this.teamRepository = Objects.requireNonNull(teamRepository);
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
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
        Hackathon h = hackathonRepository.getById(idHackathon);
        h.verificaOrganizzatore(organizzatore);
        return segnalazioneRepository.getByHackathon(h);
    }

}
