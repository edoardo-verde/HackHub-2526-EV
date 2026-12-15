package it.unicam.hackhub.dto.request;

/**
 * DTO di richiesta utilizzato dal giudice per assegnare una valutazione
 * a una sottomissione nell'ambito di un hackathon.
 *
 * @param giudizio il commento o feedback testuale espresso dal giudice
 * @param voto     il punteggio numerico assegnato alla sottomissione (compreso tra 0 e 10)
 */
public record NuovaValutazioneDto(
        String giudizio,
        int voto
) {
}

