package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record NuovaValutazioneDto(
        @NotBlank String giudizio,
        @Min(0) @Max(10) int voto
) {
}
