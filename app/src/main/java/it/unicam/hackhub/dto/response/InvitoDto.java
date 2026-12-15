package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Invito;

import java.time.LocalDateTime;

public record InvitoDto(Long id, String team, String mittente, String invitato,
                        String stato, LocalDateTime dataInvio){
    public static InvitoDto da(Invito i) {
        return new InvitoDto(i.getId(), i.getTeam().getNome(),
                i.getMittente().getUsername(), i.getInvitato().getUsername(),
                i.getStato().name(), i.getDataInvio());
    }
}
