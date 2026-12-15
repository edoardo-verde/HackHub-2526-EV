package it.unicam.hackhub.integration.calendar;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Interfaccia che definisce il contratto per i servizi di gestione e prenotazione
 * degli appuntamenti sul calendario (es. pianificazione delle call di supporto tra mentori e team).
 */
public interface CalendarService {

    /**
     * Prenota uno slot sul calendario per una call di supporto tra un mentore e un team.
     *
     * @param mentore l'{@link Utente} mentore che organizza e partecipa alla call
     * @param team    il {@link Team} destinatario del supporto
     * @param inizio  la data e l'ora di inizio dell'appuntamento
     * @param durata  la durata complessiva prevista per l'incontro
     * @return un'istanza di {@link PrenotazioneCalendar} contenente i dettagli della prenotazione effettuata
     */
    PrenotazioneCalendar prenota(Utente mentore, Team team, LocalDateTime inizio, Duration durata);

    /**
     * Annulla una prenotazione precedentemente registrata sul calendario.
     *
     * @param idPrenotazione l'identificativo univoco della prenotazione da cancellare
     */
    void annulla(String idPrenotazione);
}
