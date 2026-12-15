package it.unicam.hackhub.dto.request;

import java.time.LocalDateTime;

/**
 * DTO di richiesta utilizzato per programmare una nuova call di supporto
 * in risposta a una richiesta di un team.
 *
 * @param inizio       la data e l'ora di inizio della call
 * @param durataMinuti la durata prevista della call espressa in minuti
 */
public record NuovaCallDto(
        LocalDateTime inizio,
        Long durataMinuti
) {}

