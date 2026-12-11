package it.unicam.hackhub.dto;

import java.time.LocalDateTime;

public record NuovaCallDto(
        LocalDateTime inizio,
        Long durataMinuti
) {}
