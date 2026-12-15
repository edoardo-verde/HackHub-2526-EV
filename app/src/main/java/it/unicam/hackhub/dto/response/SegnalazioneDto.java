package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Segnalazione;

import java.time.LocalDate;

public record SegnalazioneDto(Long id, String team, String mentore, String descrizione,
                              LocalDate dataSegnalazione, String stato) {
    public static SegnalazioneDto da(Segnalazione s) {
        return new SegnalazioneDto(s.getId(), s.getTeam().getNome(), s.getMentore().getUsername(),
                s.getDescrizione(), s.getDataSegnalazione(), s.getStatoSegnalazione().name());
    }
}
