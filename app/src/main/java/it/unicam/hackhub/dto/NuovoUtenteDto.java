package it.unicam.hackhub.dto;

public record NuovoUtenteDto(
        String nomeCognome,
        String username,
        String mail,
        String password
) {}
