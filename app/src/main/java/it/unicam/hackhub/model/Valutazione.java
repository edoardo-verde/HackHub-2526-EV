package it.unicam.hackhub.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Rappresenta la valutazione assegnata dal giudice a una {@link Sottomissione}.
 * Oggetto valore incorporabile nelle entità JPA tramite {@link Embeddable},
 * composto da un giudizio testuale e da un punteggio numerico compreso tra 0 e 10.
 */
@Embeddable
public class Valutazione {

    @Column(length = 1000)
    private String giudizio;
    private int voto;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Valutazione(){}

    /**
     * Crea una nuova valutazione con il giudizio e il voto specificati.
     *
     * @param giudizio il commento o feedback testuale espresso dal giudice
     * @param voto     il punteggio numerico assegnato (deve essere compreso tra 0 e 10 inclusi)
     * @throws IllegalArgumentException se il voto è minore di 0 o maggiore di 10
     */
    public Valutazione(String giudizio, int voto) {
        this.giudizio = giudizio;
        if(voto < 0 || voto > 10)
            throw new IllegalArgumentException("Voto non valido");
        this.voto = voto;
    }

    /**
     * Restituisce il giudizio testuale associato alla valutazione.
     *
     * @return il commento del giudice
     */
    public String getGiudizio() {
        return giudizio;
    }

    /**
     * Restituisce il punteggio numerico della valutazione.
     *
     * @return il voto compreso tra 0 e 10
     */
    public int getVoto() {
        return voto;
    }
}
