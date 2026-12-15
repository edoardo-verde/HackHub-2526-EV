package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record NuovaCallDto(
        @NotNull LocalDateTime inizio,
        @NotNull @Positive Long durataMinuti
) {}
