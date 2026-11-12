package it.unicam.hackhub.dto;

import java.time.LocalDate;
import java.util.List;

public record NuovoHackathonDto(
        String nome,
        String luogo,
        LocalDate inizioIscrizioni,
        LocalDate scadenzaIscrizioni,
        LocalDate dataInizio,
        LocalDate dataFine,
        double premioInDenaro,
        int dimensioneMaxTeam,
        String usernameGiudice,
        List<String> usernameMentori
) {}
