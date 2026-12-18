package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO di risposta che espone i dettagli completi di un {@link Hackathon},
 * includendo informazioni generali, date, premio, staff e team partecipanti.
 *
 * @param id                   l'identificativo univoco dell'hackathon
 * @param nome                 il nome identificativo dell'evento
 * @param luogo                il luogo in cui si svolge l'evento
 * @param stato                il nome dello stato corrente del ciclo di vita dell'hackathon
 * @param inizioIscrizioni     la data di apertura delle iscrizioni
 * @param scadenzaIscrizioni   la data di chiusura delle iscrizioni
 * @param dataInizio           la data di inizio della competizione
 * @param dataFine             la data di conclusione della competizione
 * @param premio               l'importo del premio in denaro per il team vincitore
 * @param dimensioneMaxTeam    il numero massimo di membri consentiti per ciascun team
 * @param organizzatore        lo username dell'organizzatore dell'evento
 * @param giudice              lo username del giudice designato
 * @param mentori              la lista ordinata degli username dei mentori assegnati
 * @param teamIscritti         la lista ordinata dei nomi dei team partecipanti
 * @param vincitore            il nome del team vincitore, oppure {@code null} se non ancora proclamato
 */
public record HackathonDto(Long id, String nome, String luogo, String stato,
                           LocalDate inizioIscrizioni, LocalDate scadenzaIscrizioni,
                           LocalDate dataInizio, LocalDate dataFine,
                           BigDecimal premio, int dimensioneMaxTeam,
                           String organizzatore, String giudice,
                           List<String> mentori, List<String> teamIscritti, String vincitore, String regolamento) {

    /**
     * Crea una nuova istanza di {@link HackathonDto} a partire dall'entità di dominio {@link Hackathon}.
     *
     * @param h l'entità {@link Hackathon} da convertire
     * @return il DTO popolato con i dati dell'hackathon
     */
    public static HackathonDto da(Hackathon h) {
        return new HackathonDto(h.getId(), h.getNome(), h.getLuogo(), h.getStato().getNome(),
                h.getInizioIscrizioni(), h.getScadenzaIscrizioni(), h.getDataInizio(), h.getDataFine(),
                h.getPremioInDenaro(), h.getDimensioneMaxTeam(),
                h.getOrganizzatore().getUsername(), h.getGiudice().getUsername(),
                h.getMentori().stream().map(Utente::getUsername).sorted().toList(),
                h.getElencoTeam().stream().map(Team::getNome).sorted().toList(),
                h.getTeamVincitore() == null ? null : h.getTeamVincitore().getNome(), h.getRegolamento());
    }
}

