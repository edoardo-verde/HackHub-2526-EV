package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NuovaSegnalazioneDto(
        @NotNull Long idTeam,
        @NotBlank String descrizione
) {}
