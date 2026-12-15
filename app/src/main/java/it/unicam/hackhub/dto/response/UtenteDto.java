package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Utente;

public record UtenteDto(Long id, String nomeCognome, String username, String email, String team) {
    public static UtenteDto da(Utente u){
        return new UtenteDto(u.getId(), u.getNomeCognome(), u.getUsername(), u.getEmail(),
                u.hasTeam() ? u.getTeam().getNome() : null);
    }
}
