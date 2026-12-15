package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.util.List;

public record TeamDto(Long id, String nome, List<String> componenti, boolean impegnato, boolean datiPagamentoImpostati){
    public static TeamDto da(Team t){
        return new TeamDto(t.getId(), t.getNome(),
                t.getComponenti().stream().map(Utente::getUsername).toList(),
                t.teamImpegnato(), t.getDatiPagamento().isPresent());
    }
}
