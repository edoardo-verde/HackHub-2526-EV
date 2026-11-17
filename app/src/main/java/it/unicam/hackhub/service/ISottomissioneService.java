package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.dto.NuovaSottomissioneDto;

import java.util.Set;

public interface ISottomissioneService {
    Sottomissione invia(Long idHackathon, Utente membro, NuovaSottomissioneDto dto);
    Sottomissione aggiorna(Long idSottomissione, Utente membro, NuovaSottomissioneDto dto);
    Sottomissione getSottomissioneDelMioTeam(Long idHackathon, Utente membro) throws Exception;

    Set<Sottomissione> getSottomissioniByHackathon(Long idHackathon, Utente staff) throws Exception;
    Sottomissione getSottomissione(Long idSottomissione, Utente staff);
}
