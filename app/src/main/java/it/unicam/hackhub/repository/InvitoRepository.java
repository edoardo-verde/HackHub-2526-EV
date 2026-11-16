package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;

import java.util.List;

public class InvitoRepository extends Repository<Invito>{
    public InvitoRepository(){super();}

    public InvitoRepository(List<Invito> inviti){super(inviti);}

    public void save() {
        //TODO metodo per salvare lista in DB
    }

    public List<Invito> getInvitiByState(StatoInvito stato){
        return getAll().stream().filter(i -> i.getStato().equals(stato)).toList();
    }
}

