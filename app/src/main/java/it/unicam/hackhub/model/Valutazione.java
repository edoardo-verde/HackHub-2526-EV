package it.unicam.hackhub.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Valutazione {

    @Column(length = 1000)
    private String giudizio;
    private int voto;

    protected Valutazione(){}

    public Valutazione(String giudizio, int voto) {
        this.giudizio = giudizio;
        if(voto < 0 || voto > 10)
            throw new IllegalArgumentException("Voto non valido");
        this.voto = voto;
    }

    public String getGiudizio() {
        return giudizio;
    }

    public int getVoto() {
        return voto;
    }
}
