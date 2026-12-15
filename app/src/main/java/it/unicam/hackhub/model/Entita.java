package it.unicam.hackhub.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.util.Objects;

/**
 * Classe base astratta per tutte le entità persistenti del dominio.
 * Fornisce l'identificativo univoco autogenerato ({@code id}) e implementa
 * i criteri di uguaglianza e calcolo dell'hash coerenti con il ciclo di vita JPA.
 */
@MappedSuperclass
public abstract class Entita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Restituisce l'identificativo univoco dell'entità nel database.
     *
     * @return l'ID dell'entità, oppure {@code null} se non ancora persistita
     */
    public Long getId() {
        return id;
    }

    /**
     * Confronta questa entità con un altro oggetto per verificarne l'uguaglianza.
     * Due entità sono considerate uguali se appartengono alla stessa classe concreta
     * e possiedono lo stesso identificativo non nullo.
     *
     * @param o l'oggetto da confrontare con questa entità
     * @return {@code true} se gli oggetti rappresentano la stessa entità persistita, {@code false} altrimenti
     */
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entita entita = (Entita) o;
        return id != null && id.equals(entita.id);
    }

    /**
     * Restituisce un codice hash costante basato sulla classe concreta dell'entità,
     * garantendo la coerenza nelle collezioni anche prima e dopo l'assegnazione dell'ID.
     *
     * @return il codice hash della classe dell'entità
     */
    @Override
    public int hashCode() { return getClass().hashCode(); }
}
