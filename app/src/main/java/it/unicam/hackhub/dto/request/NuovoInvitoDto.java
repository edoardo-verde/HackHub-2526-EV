package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record NuovoInvitoDto(@NotBlank String usernameInvitato) {}
