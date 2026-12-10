package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.repository.TeamRepository;

public class SegnalazioneService implements ISeganalazioneService{
    private final SegnalazioneRepository segnalazioneRepository;
    private final TeamRepository teamRepository;

    public SegnalazioneService(SegnalazioneRepository segnalazioneRepository, TeamRepository teamRepository){
        this.segnalazioneRepository = segnalazioneRepository;
        this.teamRepository = teamRepository;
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

}
