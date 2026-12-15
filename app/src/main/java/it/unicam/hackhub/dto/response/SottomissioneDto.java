package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Valutazione;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO di risposta che espone i dati riepilogativi di una sottomissione inviata da un team
 * nell'ambito di un hackathon.
 *
 * @param id                  l'identificativo univoco della sottomissione
 * @param nome         nome della sottomissione
 * @param link       il nome dell'hackathon a cui la sottomissione appartiene
 * @param team            il nome del team autore della sottomissione
 * @param dataSottomissione la data dell'ultimo invio o modifica della sottomissione
 * @param giudizio         il punteggio numerico assegnato alla sottomissione
 * @param voto              voto della sottomissioine
 */
public record SottomissioneDto(
        Long id, String nome, String team, String link,
        LocalDate dataSottomissione, String giudizio, Integer voto
) {
    public static SottomissioneDto da(Sottomissione s) {
        Valutazione v = s.getValutazione();
        return new SottomissioneDto(s.getId(), s.getNome(), s.getTeam().getNome(), s.getLink(),
                s.getDataSottomissione(),
                v == null ? null : v.getGiudizio(),
                v == null ? null : v.getVoto());
    }
}

