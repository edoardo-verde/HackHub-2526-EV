package it.unicam.hackhub.model;

public class Valutazione {
    private String giudizio;
    private int voto;

    public Valutazione(String giudizio, int voto) {
        this.giudizio = giudizio;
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
