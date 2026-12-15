package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record NuovoHackathonDto(
        @NotBlank String nome,
        @NotBlank String luogo,
        @NotNull LocalDate inizioIscrizioni,
        @NotNull LocalDate scadenzaIscrizioni,
        @NotNull LocalDate dataInizio,
        @NotNull LocalDate dataFine,
        @NotNull @Positive @Digits(integer = 9, fraction = 2) BigDecimal premioInDenaro,
        @Positive int dimensioneMaxTeam,
        @NotBlank String usernameGiudice,
        @NotEmpty List<String> usernameMentori
) {}
