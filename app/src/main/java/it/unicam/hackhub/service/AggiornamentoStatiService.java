package it.unicam.hackhub.service;

import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathonConcluso;
import it.unicam.hackhub.repository.HackatonRepository;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

public class AggiornamentoStatiService {
    private final HackatonRepository hackatonRepository;
    private final Clock clock;

    public AggiornamentoStatiService(HackatonRepository hackatonRepository, Clock clock){
        this.hackatonRepository = Objects.requireNonNull(hackatonRepository);
        this.clock = Objects.requireNonNull(clock);
    }

    public void aggiornaTutti(){
        LocalDate oggi = LocalDate.now(clock);
        hackatonRepository.getAll().stream()
                .filter(h -> !(h.getStato() instanceof StatoHackathonConcluso))
                .forEach(h -> h.aggiornaStato(oggi));
    }
}