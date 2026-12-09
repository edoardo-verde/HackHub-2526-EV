package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.ValutazioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.dto.NuovaSottomissioneDto;

import java.util.Set;

public interface ISottomissioneService {
    Sottomissione invia(Utente membro, NuovaSottomissioneDto dto);
    void aggiorna(Long idSottomissione, Utente membro, NuovaSottomissioneDto dto);
    void valuta(Long idSottomissione, Utente giudice, ValutazioneDto valutazioneDto);
    Sottomissione getSottomissioneDelMioTeam(Long idHackathon, Utente membro);

    Set<Sottomissione> getSottomissioniByHackathon(Long idHackathon, Utente staff);
    Sottomissione getSottomissione(Long idSottomissione, Utente staff);
}
