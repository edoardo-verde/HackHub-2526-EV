package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.request.NuovaValutazioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Set;

@Service
@Transactional
public class SottomissioneService {
    private final HackathonRepository hackathonRepository;

    public SottomissioneService(HackathonRepository hackathonRepository) {
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
    }

    public Sottomissione invia(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        return hackathonRepository.trova(idHackathon)
                .inviaSottomissione(membro, new Sottomissione(dto.nome(), membro.getTeam(), dto.link()));
    }

    public void aggiorna(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        hackathonRepository.trova(idHackathon).aggiornaSottomissione(membro, dto.nome(), dto.link());
    }

    public void valuta(Long idHackathon, Long idSottomissione, Utente giudice, NuovaValutazioneDto valutazioneDto){
        hackathonRepository.trova(idHackathon).valutaSottomissione(giudice, idSottomissione,
                new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()));
    }

    @Transactional(readOnly = true)
    public Set<Sottomissione> getSottomissioni(Long idHackathon, Utente staff){
        Hackathon h = hackathonRepository.trova(idHackathon);
        h.verificaStaff(staff);
        return h.getSottomissioni();
    }


}
