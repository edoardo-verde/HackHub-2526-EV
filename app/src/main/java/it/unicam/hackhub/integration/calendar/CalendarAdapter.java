package it.unicam.hackhub.integration.calendar;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

/**
 * Adattatore che implementa {@link CalendarService} delegando le operazioni
 * di prenotazione e cancellazione degli appuntamenti a {@link CalendarEsternoApi}.
 * Converte i tipi del dominio (utenti, team, date e durate) nei formati richiesti
 * dall'API esterna.
 */
public class CalendarAdapter implements CalendarService{
    private final CalendarEsternoApi api;

    /**
     * Crea un nuovo adattatore associandolo all'implementazione dell'API esterna del calendario.
     *
     * @param api il client {@link CalendarEsternoApi} da utilizzare (non può essere {@code null})
     * @throws NullPointerException se {@code api} è {@code null}
     */
    public CalendarAdapter(CalendarEsternoApi api){
        this.api = Objects.requireNonNull(api);
    }

    /**
     * Prenota uno slot sul calendario esterno invitando il mentore e tutti i componenti del team.
     *
     * @param mentore l'{@link Utente} mentore organizzatore della call
     * @param team    il {@link Team} i cui membri parteciperanno come ospiti
     * @param inizio  la data e l'ora di inizio della prenotazione
     * @param durata  la durata complessiva dell'incontro
     * @return i dettagli della prenotazione registrata ({@link PrenotazioneCalendar})
     */
    @Override
    public PrenotazioneCalendar prenota(Utente mentore, Team team, LocalDateTime inizio, Duration durata) {
        List<String> ospiti = team.getComponenti().stream().map(Utente::getEmail).toList();
        long epoch = inizio.atZone(ZoneId.systemDefault()).toEpochSecond();
        String id;
        try {
            id = api.bookSlot(mentore.getEmail(), ospiti, epoch, (int) durata.toMinutes());
        } catch (RuntimeException e) {
            throw new OperazioneNonConsentitaException("Prenotazione non riuscita: " + e.getMessage());
        }
        return new PrenotazioneCalendar(id, inizio, inizio.plus(durata));
    }

    /**
     * Annulla una prenotazione precedentemente registrata sul calendario esterno.
     *
     * @param idPrenotazione l'identificativo univoco della prenotazione da cancellare
     */
    @Override
    public void annulla(String idPrenotazione) {
        api.cancel(idPrenotazione);
    }
}

