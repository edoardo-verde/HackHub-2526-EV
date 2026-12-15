package it.unicam.hackhub.dto.request;

import java.time.LocalDateTime;

public record NuovaCallDto(
        LocalDateTime inizio,
        Long durataMinuti
) {}
