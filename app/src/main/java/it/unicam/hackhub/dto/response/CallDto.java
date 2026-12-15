package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Call;

import java.time.LocalDateTime;

public record CallDto(Long id, String mentore, LocalDateTime inizio, LocalDateTime fine, String idPrenotazione) {
    public static CallDto da(Call c) {
        return new CallDto(c.getId(), c.getMentore().getUsername(), c.getInizio(), c.getFine(),
                c.getIdPrenotazione());
    }
}
