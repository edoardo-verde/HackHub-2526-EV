package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.ValutazioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;

import java.util.Objects;
import java.util.Set;

public class SottomissioneService {
    private final HackathonRepository hackathonRepository;

    public SottomissioneService(HackathonRepository hackathonRepository) {
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
    }

    public Sottomissione invia(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        return hackathonRepository.getById(idHackathon)
                .inviaSottomissione(membro, new Sottomissione(dto.nome(), membro.getTeam(), dto.link()));
    }

    public void aggiorna(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        hackathonRepository.getById(idHackathon).aggiornaSottomissione(membro, dto.nome(), dto.link());
    }

    public void valuta(Long idHackathon, Long idSottomissione, Utente giudice, ValutazioneDto valutazioneDto){
        hackathonRepository.getById(idHackathon).valutaSottomissione(giudice, idSottomissione,
                new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()));
    }

    public Set<Sottomissione> getSottomissioni(Long idHackathon, Utente staff){
        Hackathon h = hackathonRepository.getById(idHackathon);
        h.verificaStaff(staff);
        return h.getSottomissioni();
    }


}
