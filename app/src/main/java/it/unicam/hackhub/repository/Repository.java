package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Hackathon;

import java.util.*;

public abstract class Repository <T extends Entita>{
    private final Set<T> repository;

    public Repository(){
        this.repository = new HashSet<>();
    }

    public Repository(Set<T> repository){
        this.repository = repository;
    }

    public abstract void save();

    public Set<T> getAll(){
        return this.repository;
    }

    public Optional<T> getById(Long id){
        return repository.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public void addElement(T element){
        repository.add(element);
    }
}
