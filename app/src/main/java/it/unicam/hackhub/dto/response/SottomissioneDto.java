package it.unicam.hackhub.dto.response;

import java.time.LocalDateTime;

/**
 * DTO di risposta che espone i dati riepilogativi di una sottomissione inviata da un team
 * nell'ambito di un hackathon.
 *
 * @param id                  l'identificativo univoco della sottomissione
 * @param hackathonId         l'identificativo univoco dell'hackathon di riferimento
 * @param nomeHackathon       il nome dell'hackathon a cui la sottomissione appartiene
 * @param nomeTeam            il nome del team autore della sottomissione
 * @param ultimoAggiornamento la data e l'ora dell'ultimo invio o modifica della sottomissione
 * @param valutazione         il punteggio numerico assegnato alla sottomissione
 */
public record SottomissioneDto(
        Long id,
        Long hackathonId,
        String nomeHackathon,
        String nomeTeam,
        LocalDateTime ultimoAggiornamento,
        int valutazione
) { }

