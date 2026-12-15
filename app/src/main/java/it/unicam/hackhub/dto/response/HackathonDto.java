package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record HackathonDto(Long id, String nome, String luogo, String stato,
                           LocalDate inizioIscrizioni, LocalDate scadenzaIscrizioni,
                           LocalDate dataInizio, LocalDate dataFine,
                           BigDecimal premio, int dimensioneMaxTeam,
                           String organizzatore, String giudice,
                           List<String> mentori, List<String> teamIscritti, String vincitore) {
    public static HackathonDto da(Hackathon h) {
        return new HackathonDto(h.getId(), h.getNome(), h.getLuogo(), h.getStato().getNome(),
                h.getInizioIscrizioni(), h.getScadenzaIscrizioni(), h.getDataInizio(), h.getDataFine(),
                h.getPremioInDenaro(), h.getDimensioneMaxTeam(),
                h.getOrganizzatore().getUsername(), h.getGiudice().getUsername(),
                h.getMentori().stream().map(Utente::getUsername).sorted().toList(),
                h.getElencoTeam().stream().map(Team::getNome).sorted().toList(),
                h.getTeamVincitore() == null ? null : h.getTeamVincitore().getNome());
    }
}
