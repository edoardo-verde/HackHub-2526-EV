package it.unicam.hackhub.repository.converter;

import it.unicam.hackhub.model.stato.*;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StatoHackathonConverter implements AttributeConverter<StatoHackathon, String> {
    @Override
    public String convertToDatabaseColumn(StatoHackathon statoHackathon) {
        return statoHackathon == null ? null : statoHackathon.getCodice();
    }

    @Override
    public StatoHackathon convertToEntityAttribute(String s) {
        return s == null ? null : StatoHackathon.daCodice(s);
    }
}
