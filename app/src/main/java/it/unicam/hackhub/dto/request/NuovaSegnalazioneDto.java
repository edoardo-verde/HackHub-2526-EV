package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO di richiesta utilizzato da un mentore per inoltrare una nuova segnalazione
 * nei confronti di un team partecipante a un hackathon.
 *
 * @param idTeam      l'identificativo univoco del team da segnalare
 * @param descrizione la descrizione dettagliata del motivo della segnalazione
 */
public record NuovaSegnalazioneDto(
        @NotNull Long idTeam,
        @NotBlank String descrizione
) {}

