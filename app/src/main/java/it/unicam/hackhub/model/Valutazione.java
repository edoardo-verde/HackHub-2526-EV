package it.unicam.hackhub.model;

public class Valutazione {
    private String giudizio;
    private int voto;

    public Valutazione(String giudizio, int voto) {
        this.giudizio = giudizio;
        if(voto < 0 || voto > 100)
            throw new IllegalArgumentException("Voto non valido");
        this.voto = voto;
    }

    public String getGiudizio() {
        return giudizio;
    }

    public void setGiudizio(String giudizio) {
        this.giudizio = giudizio;
    }

    public int getVoto() {
        return voto;
    }

    public void setVoto(int voto) {this.voto = voto;}
}
