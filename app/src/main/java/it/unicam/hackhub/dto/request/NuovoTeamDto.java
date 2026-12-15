package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato per la creazione di un nuovo team da parte di un utente.
 *
 * @param nome il nome univoco scelto per il team (non vuoto)
 */
public record NuovoTeamDto(
        @NotBlank String nome
) {}

