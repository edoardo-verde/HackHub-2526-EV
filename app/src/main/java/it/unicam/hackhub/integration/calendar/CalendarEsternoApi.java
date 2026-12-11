package it.unicam.hackhub.integration.calendar;

import java.util.*;

public class CalendarEsternoApi {
    private final Map<String, List<long[]>> occupati = new HashMap<>();

    public String bookSlot(String organizerEmail, List<String> guestEmails, long startEpoch, int minutes) {
        long fine = startEpoch + minutes * 60L;
        List<long[]> slot = occupati.computeIfAbsent(organizerEmail, k -> new ArrayList<>());
        if (slot.stream().anyMatch(s -> startEpoch < s[1] && fine > s[0]))
            throw new IllegalStateException("Slot già occupato.");
        slot.add(new long[]{startEpoch, fine});
        return UUID.randomUUID().toString();
    }

    public void cancel(String bookingId) {}
}
