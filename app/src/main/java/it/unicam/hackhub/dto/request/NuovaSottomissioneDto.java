package it.unicam.hackhub.dto.request;

/**
 * DTO di richiesta utilizzato per inviare o aggiornare la sottomissione
 * di un progetto da parte di un team in un hackathon.
 *
 * @param nome il titolo o nome identificativo del progetto
 * @param link il collegamento (URL) al repository o elaborato del progetto
 */
public record NuovaSottomissioneDto(
        String nome,
        String link
) {}

