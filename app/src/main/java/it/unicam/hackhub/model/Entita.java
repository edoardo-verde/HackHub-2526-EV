package it.unicam.hackhub.model;

import java.util.Objects;

public abstract class Entita {
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if(this.id != null)
            throw new IllegalArgumentException("Id già assegnato.");
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Entita entita = (Entita) o;
        return Objects.equals(id, entita.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
