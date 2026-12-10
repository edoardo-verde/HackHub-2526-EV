package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class TeamRepository extends Repository<Team>{
    public TeamRepository(){super();}

    public TeamRepository(Set<Team> teams){super(teams);}

    public void save(){
        //TODO metodo per salvare lista in DB
    }

    public Optional<Team> getByName(String nome){
        return getAll().stream().filter(t -> t.getNome().equals(nome)).findFirst();
    }

    public Optional<Team> getByUtente(Utente utente){
        return getAll().stream().filter(t -> t.getComponenti().contains(utente)).findFirst();
    }

}
