package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Invito;

import java.time.LocalDateTime;

/**
 * DTO di risposta che espone i dettagli di un {@link Invito} inviato a un utente
 * per entrare a far parte di un team.
 *
 * @param id        l'identificativo univoco dell'invito
 * @param team      il nome del team a cui l'utente è stato invitato
 * @param mittente  lo username dell'utente che ha inviato l'invito
 * @param invitato  lo username dell'utente destinatario dell'invito
 * @param stato     lo stato corrente dell'invito (es. {@code PENDENTE}, {@code ACCETTATO}, {@code RIFIUTATO})
 * @param dataInvio la data e l'ora in cui l'invito è stato inviato
 */
public record InvitoDto(Long id, String team, String mittente, String invitato,
                        String stato, LocalDateTime dataInvio){

    /**
     * Crea una nuova istanza di {@link InvitoDto} a partire dall'entità di dominio {@link Invito}.
     *
     * @param i l'entità {@link Invito} da convertire
     * @return il DTO popolato con i dati dell'invito
     */
    public static InvitoDto da(Invito i) {
        return new InvitoDto(i.getId(), i.getTeam().getNome(),
                i.getMittente().getUsername(), i.getInvitato().getUsername(),
                i.getStato().name(), i.getDataInvio());
    }
}

