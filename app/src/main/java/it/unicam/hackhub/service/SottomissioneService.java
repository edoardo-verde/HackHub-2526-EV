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
    HackatonRepository hackatonRepository;

    public SottomissioneService(HackatonRepository hackatonRepository) {
        this.hackatonRepository = hackatonRepository;
    }

    public Sottomissione invia(Utente membro, NuovaSottomissioneDto dto){
        Sottomissione sottomissione = new Sottomissione(dto.nome(), membro.getTeam(), dto.link());
        membro.getTeam().getHackatonInCorso().inviaSottomissione(membro,sottomissione);
        return sottomissione;
    }
    public void aggiorna(Long idSottomissione, Utente membro, NuovaSottomissioneDto dto){
        Sottomissione sottomissione = membro.getTeam().getHackatonInCorso().getSottomissioneDi(membro.getTeam())
                .orElseThrow(() -> new NoSuchElementException("Sottomissione non trovata."));
        sottomissione.aggiorna(dto.nome(), dto.link(), membro);
    }

    public void valuta(Long idHackathon, Long idSottomissione, Utente giudice, ValutazioneDto valutazioneDto){
        hackatonRepository.getById(idHackathon).getSottomissione(idSottomissione)
                .orElseThrow(()-> new NoSuchElementException("Sottomissione non trovata."))
                .setValutazione(new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()), giudice);
    }


}
