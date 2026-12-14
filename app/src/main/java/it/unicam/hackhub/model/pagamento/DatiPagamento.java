package it.unicam.hackhub.model.pagamento;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public record DatiPagamento(
        @Enumerated(EnumType.STRING) @Column(name = "metodo_pagamento") MetodoPagamento metodo,
        @Column(name = "coordinata_pagamento") String coordinata
){
    public DatiPagamento{
        if(metodo == null)
            throw new IllegalArgumentException("Metodo di pagamento obbligatorio.");
        if(coordinata == null || !metodo.coordinataValida(coordinata))
            throw new IllegalArgumentException(coordinata + " non è una coordinata valida per " + metodo);
    }
}
