package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NuovoUtenteDto(
        @NotBlank String nomeCognome,
        @NotBlank String username,
        @NotBlank @Email String mail,
        @NotBlank @Size(min = 6) String password
) {}
