package it.unicam.hackhub.dto.response;

import java.time.LocalDateTime;

public record SottomissioneDto(
        Long id,
        Long hackathonId,
        String nomeHackathon,
        String nomeTeam,
        LocalDateTime ultimoAggiornamento,
        int valutazione
) { }
