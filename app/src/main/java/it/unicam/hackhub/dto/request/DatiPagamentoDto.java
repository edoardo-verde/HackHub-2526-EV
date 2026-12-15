package it.unicam.hackhub.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO di richiesta utilizzato per ricevere i dati di pagamento di un team
 * (es. durante la configurazione del metodo di accredito per le vincite).
 *
 * @param metodoPagamento il nome del metodo di pagamento scelto (es. {@code PAYPAL}, {@code BONIFICO})
 * @param coordinata      la coordinata associata al metodo di pagamento (es. indirizzo email o codice IBAN)
 */
public record DatiPagamentoDto(
        @NotBlank String metodoPagamento,
        @NotBlank String coordinata
) {}

