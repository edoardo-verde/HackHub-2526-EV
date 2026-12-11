package it.unicam.hackhub.integration.calendar;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

public class CalendarAdapter implements CalendarService{
    private final CalendarEsternoApi api;

    public CalendarAdapter(CalendarEsternoApi api){
        this.api = Objects.requireNonNull(api);
    }

    @Override
    public PrenotazioneCalendar prenota(Utente mentore, Team team, LocalDateTime inizio, Duration durata) {
        List<String> ospiti = team.getComponenti().stream().map(Utente::getEmail).toList();
        long epoch = inizio.atZone(ZoneId.systemDefault()).toEpochSecond();
        String id = api.bookSlot(mentore.getEmail(), ospiti, epoch, (int) durata.toMinutes());
        return new PrenotazioneCalendar(id, inizio, inizio.plus(durata));
    }

    @Override
    public void annulla(String idPrenotazione) {
        api.cancel(idPrenotazione);
    }
}
