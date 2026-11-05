package it.unicam.hackhub.model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String nome;
    private List<Utente> componenti;

    public Team(String nome){
        this.nome = nome;
        this.componenti = new ArrayList<>();
    }

    public Team(String nome, List<Utente> componenti){
        this.nome = nome;
        this.componenti = componenti;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Utente> getComponenti(){
        return this.componenti;
    }

    public void aggiungiUtente(Utente utente){
        componenti.add(utente);
    }


}
