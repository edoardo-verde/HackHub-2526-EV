package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato dall'organizzatore per proclamare il team vincitore
 * al termine di un hackathon.
 *
 * @param idTeam l'identificativo univoco del team designato come vincitore
 */
public record ProclamazioneDto(@NotBlank Long idTeam) {}

