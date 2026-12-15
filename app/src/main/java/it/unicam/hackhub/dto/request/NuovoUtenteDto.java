package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO di richiesta utilizzato per la registrazione di un nuovo utente sulla piattaforma.
 *
 * @param nomeCognome il nome e cognome dell'utente (non vuoto)
 * @param username    lo username univoco scelto per l'account (non vuoto)
 * @param mail        l'indirizzo email univoco dell'utente (formato email valido e non vuoto)
 * @param password    la password dell'account (non vuota e lunga almeno 6 caratteri)
 */
public record NuovoUtenteDto(
        @NotBlank String nomeCognome,
        @NotBlank String username,
        @NotBlank @Email String mail,
        @NotBlank @Size(min = 6) String password
) {}

