package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record NuovaSottomissioneDto(
        @NotBlank String nome,
        @NotBlank String link
) {}
