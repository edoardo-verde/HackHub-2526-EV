package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato dall'organizzatore per aggiungere un nuovo mentore
 * allo staff di un hackathon.
 *
 * @param mentoreUsername lo username dell'utente da aggiungere come mentore (non vuoto)
 */
public record NuovoMentoreDto(@NotBlank String mentoreUsername) {}

