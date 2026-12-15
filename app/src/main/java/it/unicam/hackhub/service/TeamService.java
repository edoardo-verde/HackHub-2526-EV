package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.DatiPagamentoDto;
import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import it.unicam.hackhub.model.pagamento.MetodoPagamento;
import it.unicam.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@Transactional
public class TeamService {
    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = Objects.requireNonNull(teamRepository);
    }

    public Team creaTeam(NuovoTeamDto nuovoTeamDto, Utente richiedente){
        Team team = new Team(nuovoTeamDto.nome(), richiedente);
        if(teamRepository.findByNome(team.getNome()).isPresent())
            throw new IllegalStateException("Team già esistente");
        teamRepository.save(team);
        return team;
    }

    public void abbandonaTeam(Utente utente) {
        if (!utente.hasTeam())
            throw new IllegalStateException("L'utente non appartiene ad alcun team.");
        utente.getTeam().eliminaUtente(utente);
    }

    public void impostaDatiPagamento(Utente membro, DatiPagamentoDto dati){
        MetodoPagamento metodo = MetodoPagamento.valueOf(dati.metodoPagamento().toUpperCase());
        membro.getTeam().impostaDatiPagamento(membro, new DatiPagamento(metodo, dati.coordinata()));
    }

}
