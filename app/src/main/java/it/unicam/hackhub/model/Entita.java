package it.unicam.hackhub.model;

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
}
