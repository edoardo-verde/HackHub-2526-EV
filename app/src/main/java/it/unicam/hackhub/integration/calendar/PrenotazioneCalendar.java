package it.unicam.hackhub.integration.calendar;

import java.time.LocalDateTime;

/**
 * Record che rappresenta i dettagli di una prenotazione effettuata sul calendario esterno.
 *
 * @param id     l'identificativo univoco della prenotazione assegnato dal servizio di calendario
 * @param inizio la data e l'ora di inizio dell'appuntamento
 * @param fine   la data e l'ora di conclusione dell'appuntamento
 */
public record PrenotazioneCalendar(
        String id,
        LocalDateTime inizio,
        LocalDateTime fine
) {}

