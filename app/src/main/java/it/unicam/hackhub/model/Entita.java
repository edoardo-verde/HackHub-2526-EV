package it.unicam.hackhub.model;

public abstract class Entita {
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) throws Exception {
        if(this.id != null)
            throw new Exception("Id già assegnato.");
        this.id = id;
    }
}
