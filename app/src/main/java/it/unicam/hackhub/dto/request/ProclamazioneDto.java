package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ProclamazioneDto(@NotBlank Long idTeam) {}
