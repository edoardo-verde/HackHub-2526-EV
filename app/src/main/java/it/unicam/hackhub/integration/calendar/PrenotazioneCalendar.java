package it.unicam.hackhub.integration.calendar;

import java.time.LocalDateTime;

public record PrenotazioneCalendar(
        String id,
        LocalDateTime inizio,
        LocalDateTime fine
) {}
