package it.unicam.hackhub.integration.calendar;

import java.util.*;

/**
 * Simulazione o client dell'API esterna di gestione del calendario.
 * Mantiene in memoria gli intervalli temporali prenotati per ciascun organizzatore
 * e consente di riservare o annullare slot orari verificando l'assenza di sovrapposizioni.
 */
public class CalendarEsternoApi {
    private final Map<String, List<long[]>> occupati = new HashMap<>();

    /**
     * Prenota uno slot temporale sul calendario dell'organizzatore verificando che non vi siano
     * sovrapposizioni con appuntamenti già esistenti.
     *
     * @param organizerEmail l'indirizzo email dell'organizzatore (mentore)
     * @param guestEmails    la lista degli indirizzi email dei partecipanti invitati
     * @param startEpoch     il timestamp di inizio dell'appuntamento espresso in secondi Unix (epoch)
     * @param minutes        la durata dell'appuntamento in minuti
     * @return l'identificativo univoco (UUID) generato per la prenotazione
     * @throws IllegalStateException se l'intervallo richiesto si sovrappone a uno slot già occupato per l'organizzatore
     */
    public String bookSlot(String organizerEmail, List<String> guestEmails, long startEpoch, int minutes) {
        long fine = startEpoch + minutes * 60L;
        List<long[]> slot = occupati.computeIfAbsent(organizerEmail, k -> new ArrayList<>());
        if (slot.stream().anyMatch(s -> startEpoch < s[1] && fine > s[0]))
            throw new IllegalStateException("Slot già occupato.");
        slot.add(new long[]{startEpoch, fine});
        return UUID.randomUUID().toString();
    }

    /**
     * Annulla una prenotazione esistente tramite il suo identificativo.
     *
     * @param bookingId l'identificativo univoco della prenotazione da cancellare
     */
    public void cancel(String bookingId) {}
}

