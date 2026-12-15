package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Valutazione;

import java.time.LocalDate;

public record SottomissioneDto(Long id, String nome, String team, String link,
                               LocalDate dataSottomissione, String giudizio, Integer voto) {
    public static SottomissioneDto da(Sottomissione s) {
        Valutazione v = s.getValutazione();
        return new SottomissioneDto(s.getId(), s.getNome(), s.getTeam().getNome(), s.getLink(),
                s.getDataSottomissione(),
                v == null ? null : v.getGiudizio(),
                v == null ? null : v.getVoto());
    }
}
