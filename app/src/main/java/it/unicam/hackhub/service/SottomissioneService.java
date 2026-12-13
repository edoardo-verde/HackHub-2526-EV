package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.ValutazioneDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.TeamRepository;

import java.util.NoSuchElementException;
import java.util.Set;

public class SottomissioneService implements ISottomissioneService{
    private final HackatonRepository hackatonRepository;

    public SottomissioneService(HackatonRepository hackatonRepository) {
        this.hackatonRepository = hackatonRepository;
    }

    public Sottomissione invia(Utente membro, NuovaSottomissioneDto dto){
        Sottomissione sottomissione = new Sottomissione(dto.nome(), membro.getTeam(), dto.link());
        membro.getTeam().getHackatonInCorso().inviaSottomissione(membro,sottomissione);
        return sottomissione;
    }

    public void aggiorna(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        hackatonRepository.getById(idHackathon).aggiornaSottomissione(membro, dto.nome(), dto.link());
    }

    public void valuta(Long idHackathon, Long idSottomissione, Utente giudice, ValutazioneDto valutazioneDto){
        hackatonRepository.getById(idHackathon).valutaSottomissione(giudice, idSottomissione,
                new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()));
    }

    public Set<Sottomissione> getSottomissioni(Long idHackathon, Utente staff){
        hackatonRepository.getById(idHackathon).verificaStaff(staff);
        return hackatonRepository.getById(idHackathon).getSottomissioni();
    }


}
