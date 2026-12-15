package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato per inviare una nuova richiesta di supporto
 * da parte di un team durante lo svolgimento di un hackathon.
 *
 * @param descrizione la descrizione dettagliata del problema o della necessità di supporto
 */
public record NuovaRichiestaSupportoDto(
        @NotBlank String descrizione
) {}


