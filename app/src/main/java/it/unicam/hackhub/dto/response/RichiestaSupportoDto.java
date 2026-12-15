package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.RichiestaSupporto;

import java.time.LocalDateTime;

public record RichiestaSupportoDto(Long id, String team, String autore, String descrizione,
                                   LocalDateTime dataRichiesta, String stato, CallDto call) {
    public static RichiestaSupportoDto da(RichiestaSupporto r) {
        return new RichiestaSupportoDto(r.getId(), r.getTeam().getNome(), r.getAutore().getUsername(),
                r.getDescrizione(), r.getDataRichiesta(), r.getStato().name(),
                r.getCall() == null ? null : CallDto.da(r.getCall()));
    }
}
