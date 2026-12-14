package it.unicam.hackhub.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record NuovoHackathonDto(
        String nome,
        String luogo,
        LocalDate inizioIscrizioni,
        LocalDate scadenzaIscrizioni,
        LocalDate dataInizio,
        LocalDate dataFine,
        BigDecimal premioInDenaro,
        int dimensioneMaxTeam,
        String usernameGiudice,
        List<String> usernameMentori
) {}
