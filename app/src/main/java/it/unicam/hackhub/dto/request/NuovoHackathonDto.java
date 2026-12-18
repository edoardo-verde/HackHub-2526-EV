package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO di richiesta utilizzato dall'organizzatore per la creazione di un nuovo hackathon.
 * Include i vincoli di validazione sintattica sui campi obbligatori e sui formati richiesti.
 *
 * @param nome                 il nome identificativo dell'hackathon (non vuoto)
 * @param luogo                il luogo in cui si svolge l'evento (non vuoto)
 * @param inizioIscrizioni     la data di apertura delle iscrizioni
 * @param scadenzaIscrizioni   la data di chiusura delle iscrizioni
 * @param dataInizio           la data di inizio della competizione
 * @param dataFine             la data di conclusione della competizione
 * @param premioInDenaro       l'importo positivo del premio in denaro (massimo 9 cifre intere e 2 decimali)
 * @param dimensioneMaxTeam    il numero massimo positivo di membri consentiti per ciascun team
 * @param usernameGiudice      lo username dell'utente designato come giudice (non vuoto)
 * @param usernameMentori      la lista non vuota degli username dei mentori assegnati all'evento
 */
public record NuovoHackathonDto(
        @NotBlank String nome,
        @NotBlank String luogo,
        @NotNull LocalDate inizioIscrizioni,
        @NotNull LocalDate scadenzaIscrizioni,
        @NotNull LocalDate dataInizio,
        @NotNull LocalDate dataFine,
        @NotNull @Positive @Digits(integer = 9, fraction = 2) BigDecimal premioInDenaro,
        @Positive int dimensioneMaxTeam,
        @NotBlank String usernameGiudice,
        @NotEmpty List<String> usernameMentori,
        @NotBlank @Size(max = 5000) String regolamento
) {}

