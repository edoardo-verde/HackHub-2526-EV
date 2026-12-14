package it.unicam.hackhub.model;

public class Valutazione {
    private final String giudizio;
    private final int voto;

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
