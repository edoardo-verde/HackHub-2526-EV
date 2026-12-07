package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSottomissioneDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.SottomissioneRepository;

import java.util.Set;

public class SottomissioneService implements ISottomissioneService{
    SottomissioneRepository sottomissioneRepository;
    HackatonRepository hackatonRepository;

    public SottomissioneService(SottomissioneRepository sottomissioneRepository, HackatonRepository hackatonRepository) {
        this.sottomissioneRepository = sottomissioneRepository;
        this.hackatonRepository = hackatonRepository;
    }

    public Sottomissione invia(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        return null;
    }
    public Sottomissione aggiorna(Long idSottomissione, Utente membro, NuovaSottomissioneDto dto){
        return null;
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
