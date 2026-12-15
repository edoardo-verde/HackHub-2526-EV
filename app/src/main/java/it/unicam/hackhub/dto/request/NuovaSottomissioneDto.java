package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato per inviare o aggiornare la sottomissione
 * di un progetto da parte di un team in un hackathon.
 *
 * @param nome il titolo o nome identificativo del progetto
 * @param link il collegamento (URL) al repository o elaborato del progetto
 */
public record NuovaSottomissioneDto(
        @NotBlank String nome,
        @NotBlank String link
) {}

