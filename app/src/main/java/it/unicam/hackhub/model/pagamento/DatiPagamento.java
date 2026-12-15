package it.unicam.hackhub.model.pagamento;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

/**
 * Rappresenta le informazioni necessarie per effettuare un pagamento verso un beneficiario.
 * Oggetto valore incorporabile nelle entità JPA tramite {@link Embeddable}.
 *
 * @param metodo     il metodo di pagamento selezionato (non può essere {@code null})
 * @param coordinata l'identificativo o coordinata associata al metodo (es. IBAN, indirizzo email)
 */
@Embeddable
public record DatiPagamento(
        @Enumerated(EnumType.STRING) @Column(name = "metodo_pagamento") MetodoPagamento metodo,
        @Column(name = "coordinata_pagamento") String coordinata
){
    /**
     * Valida i dati di pagamento verificando che il metodo sia specificato
     * e che la coordinata rispetti il formato previsto dal metodo stesso.
     *
     * @throws IllegalArgumentException se {@code metodo} è {@code null} oppure se
     *                                  {@code coordinata} è {@code null} o non valida per il metodo indicato
     */
    public DatiPagamento{
        if(metodo == null)
            throw new IllegalArgumentException("Metodo di pagamento obbligatorio.");
        if(coordinata == null || !metodo.coordinataValida(coordinata))
            throw new IllegalArgumentException(coordinata + " non è una coordinata valida per " + metodo);
    }
}
