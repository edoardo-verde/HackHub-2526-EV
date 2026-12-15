package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotNull;

/**
 * DTO di richiesta utilizzato dall'organizzatore per proclamare il team vincitore
 * al termine di un hackathon.
 *
 * @param idTeam l'identificativo univoco del team designato come vincitore
 */
public record ProclamazioneDto(@NotNull Long idTeam) {}

