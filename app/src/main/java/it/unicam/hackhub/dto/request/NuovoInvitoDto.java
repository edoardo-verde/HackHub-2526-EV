package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato da un membro di un team per inviare un invito
 * a un altro utente affinché si unisca al gruppo.
 *
 * @param usernameInvitato lo username dell'utente destinatario dell'invito (non vuoto)
 */
public record NuovoInvitoDto(@NotBlank String usernameInvitato) {}

