package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Set;

@Service
@Transactional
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

    public Segnalazione segnala(NuovaSegnalazioneDto dto, Utente richiedente){
        Segnalazione segnalazione = new Segnalazione(teamRepository.trova(dto.idTeam()), richiedente,
                dto.descrizione());
        segnalazioneRepository.save(segnalazione);
        return segnalazione;
    }

    public void accettaSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.trova(idSegnalazione).accetta(richiedente);
    }

    public void respingiSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.trova(idSegnalazione).respingi(richiedente);
    }

    @Transactional(readOnly = true)
    public Set<Segnalazione> getSegnalazioni(Long idHackathon, Utente organizzatore) {
        Hackathon h = hackathonRepository.trova(idHackathon);
        h.verificaOrganizzatore(organizzatore);
        return segnalazioneRepository.findByHackathon(h);
    }

}
