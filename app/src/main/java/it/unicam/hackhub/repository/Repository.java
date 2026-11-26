package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Entita;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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

    public Set<T> getStreamToSet(Predicate<T> predicate){
        return getAll().stream().filter(predicate).collect(Collectors.toSet());
    }

    public T getById(Long id) {
        return repository.stream().filter(e -> id.equals(e.getId())).findFirst()
                .orElseThrow(() -> new NoSuchElementException("Nessun elemento trovat con questo id."));
    }

    public void addElement(T element){
        repository.add(element);
    }
}
