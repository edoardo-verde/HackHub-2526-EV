package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Utente;

/**
 * DTO di risposta che espone i dati pubblici di un {@link Utente} registrato sulla piattaforma,
 * omettendo informazioni sensibili come la password.
 *
 * @param id          l'identificativo univoco dell'utente
 * @param nomeCognome il nome e cognome dell'utente
 * @param username    lo username univoco dell'utente
 * @param email       l'indirizzo email dell'utente
 * @param team        il nome del team a cui appartiene l'utente, oppure {@code null} se non è membro di alcun team
 */
public record UtenteDto(Long id, String nomeCognome, String username, String email, String team) {

    /**
     * Crea una nuova istanza di {@link UtenteDto} a partire dall'entità di dominio {@link Utente}.
     *
     * @param u l'entità {@link Utente} da convertire
     * @return il DTO popolato con i dati dell'utente
     */
    public static UtenteDto da(Utente u){
        return new UtenteDto(u.getId(), u.getNomeCognome(), u.getUsername(), u.getEmail(),
                u.hasTeam() ? u.getTeam().getNome() : null);
    }
}

