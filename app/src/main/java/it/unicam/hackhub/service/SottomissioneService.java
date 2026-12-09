package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.ValutazioneDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.SottomissioneRepository;
import it.unicam.hackhub.repository.TeamRepository;

import java.util.Set;

public class SottomissioneService implements ISottomissioneService{
    SottomissioneRepository sottomissioneRepository;
    HackatonRepository hackatonRepository;
    TeamRepository teamRepository;

    public SottomissioneService(SottomissioneRepository sottomissioneRepository, HackatonRepository hackatonRepository) {
        this.sottomissioneRepository = sottomissioneRepository;
        this.hackatonRepository = hackatonRepository;
    }

    public Sottomissione invia(Utente membro, NuovaSottomissioneDto dto){
        Sottomissione sottomissione = new Sottomissione(dto.nome(), membro.getTeam(), dto.link());
        sottomissioneRepository.addElement(sottomissione);
        return sottomissione;
    }
    public void aggiorna(Long idSottomissione, Utente membro, NuovaSottomissioneDto dto){
        Sottomissione sottomissione = sottomissioneRepository.getById(idSottomissione);
        if(!sottomissione.getTeam().getComponenti().contains(membro))
            throw new AccessoNegatoException("Solo i componenti del team possono aggiornare una sottomissione");
        if(!sottomissione.getNome().equals(dto.nome())) sottomissione.setNome(dto.nome());
        if(!sottomissione.getLink().equals(dto.link())) sottomissione.setLink(dto.link());
    }

    public void valuta(Long idSottomissione, Utente giudice, ValutazioneDto valutazioneDto){
        sottomissioneRepository.getById(idSottomissione)
                .setValutazione(new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()), giudice);
    }

    public Sottomissione getSottomissioneDelMioTeam(Long idHackathon, Utente membro) {
        return sottomissioneRepository
                .getByHackathonAndTeam(hackatonRepository.getById(idHackathon), membro.getTeam());
    }

    public Set<Sottomissione> getSottomissioniByHackathon(Long idHackathon, Utente staff) {
        if(!hackatonRepository.getById(idHackathon).isStaff(staff))
            throw new AccessoNegatoException("Solo lo staff può consultare tutte le sottomissioni.");
        return sottomissioneRepository.getByHackathon(hackatonRepository.getById(idHackathon));
    }

    public Sottomissione getSottomissione(Long idSottomissione, Utente staff){
        if(!sottomissioneRepository.getById(idSottomissione).getHackathon().isStaff(staff))
            throw new AccessoNegatoException("Solo lo staff può consultare tutte le sottomissioni");
        return sottomissioneRepository.getById(idSottomissione);
    }


}
