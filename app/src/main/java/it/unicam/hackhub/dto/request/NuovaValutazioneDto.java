package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato dal giudice per assegnare una valutazione
 * a una sottomissione nell'ambito di un hackathon.
 *
 * @param giudizio il commento o feedback testuale espresso dal giudice
 * @param voto     il punteggio numerico assegnato alla sottomissione (compreso tra 0 e 10)
 */
public record NuovaValutazioneDto(
        @NotBlank String giudizio,
        @Min(0) @Max(10) int voto
) {
}

