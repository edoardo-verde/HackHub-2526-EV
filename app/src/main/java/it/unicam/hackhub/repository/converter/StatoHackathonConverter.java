package it.unicam.hackhub.repository.converter;

import it.unicam.hackhub.model.stato.*;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Convertitore JPA applicato automaticamente ({@code autoApply = true}) per persistere
 * gli oggetti del pattern State {@link StatoHackathon} come stringhe nel database
 * tramite il rispettivo codice identificativo, e ricostruirli in fase di lettura.
 */
@Converter(autoApply = true)
public class StatoHackathonConverter implements AttributeConverter<StatoHackathon, String> {

    /**
     * Converte un'istanza di {@link StatoHackathon} nel codice testuale da salvare
     * nella colonna del database.
     *
     * @param statoHackathon lo stato dell'hackathon da convertire
     * @return il codice identificativo dello stato, oppure {@code null} se lo stato è {@code null}
     */
    @Override
    public String convertToDatabaseColumn(StatoHackathon statoHackathon) {
        return statoHackathon == null ? null : statoHackathon.getCodice();
    }

    /**
     * Ricostruisce l'istanza concreta di {@link StatoHackathon} a partire dal codice
     * letto dal database.
     *
     * @param s il codice testuale dello stato memorizzato nel database
     * @return l'istanza corrispondente di {@link StatoHackathon}, oppure {@code null} se la stringa è {@code null}
     */
    @Override
    public StatoHackathon convertToEntityAttribute(String s) {
        return s == null ? null : StatoHackathon.daCodice(s);
    }
}

