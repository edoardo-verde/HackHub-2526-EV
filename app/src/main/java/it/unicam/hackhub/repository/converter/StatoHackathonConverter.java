package it.unicam.hackhub.repository.converter;

import it.unicam.hackhub.model.stato.*;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StatoHackathonConverter implements AttributeConverter<StatoHackathon, String> {
    @Override
    public String convertToDatabaseColumn(StatoHackathon statoHackathon) {
        if(statoHackathon == null) return null;
        return switch(statoHackathon){
            case StatoHackathonIscrizione s -> "ISCRIZIONE";
            case StatoHackathonCorso s -> "IN_CORSO";
            case StatoHackathonValutazione s -> "IN_VALUTAZIONE";
            case StatoHackathonConcluso s -> "CONCLUSO";
            default -> throw new IllegalArgumentException("Stato sconosciuto " + statoHackathon.getNome());
        };
    }

    @Override
    public StatoHackathon convertToEntityAttribute(String s) {
        if(s == null) return null;
        return switch(s){
          case "ISCRIZIONE" -> new StatoHackathonIscrizione();
          case "IN_CORSO" -> new StatoHackathonCorso();
          case "IN_VALUTAZIONE" -> new StatoHackathonValutazione();
          case "CONCLUSO" -> new StatoHackathonConcluso();
            default -> throw new IllegalArgumentException("Stato sconosciuto " + s);
        };
    }
}
