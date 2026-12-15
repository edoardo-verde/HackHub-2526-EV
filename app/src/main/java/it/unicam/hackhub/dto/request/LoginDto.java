package it.unicam.hackhub.dto.request;

/**
 * DTO di richiesta utilizzato per l'autenticazione di un utente sulla piattaforma.
 *
 * @param username lo username identificativo dell'utente
 * @param password la password dell'account
 */
public record LoginDto(
        String username,
        String password
) {}

