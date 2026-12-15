package it.unicam.hackhub.dto.request;

/**
 * DTO di richiesta utilizzato per inviare una nuova richiesta di supporto
 * da parte di un team durante lo svolgimento di un hackathon.
 *
 * @param descrizione la descrizione dettagliata del problema o della necessità di supporto
 */
public record NuovaRichiestaSupportoDto(
        String descrizione
) {}


