package it.unicam.hackhub.integration.calendar;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.time.Duration;
import java.time.LocalDateTime;

public interface CalendarService {
    PrenotazioneCalendar prenota(Utente mentore, Team team, LocalDateTime inizio, Duration durata);
    void annulla(String idPrenotazione);
}
