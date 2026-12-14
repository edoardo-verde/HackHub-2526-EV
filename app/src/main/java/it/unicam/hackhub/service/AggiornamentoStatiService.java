package it.unicam.hackhub.service;

import it.unicam.hackhub.model.stato.StatoHackathonConcluso;
import it.unicam.hackhub.repository.HackathonRepository;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

public class AggiornamentoStatiService {
    private final HackathonRepository hackathonRepository;
    private final Clock clock;

    public AggiornamentoStatiService(HackathonRepository hackathonRepository, Clock clock){
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
        this.clock = Objects.requireNonNull(clock);
    }

    public void aggiornaTutti(){
        LocalDate oggi = LocalDate.now(clock);
        hackathonRepository.getAll().stream()
                .filter(h -> !(h.getStato() instanceof StatoHackathonConcluso))
                .forEach(h -> h.aggiornaStato(oggi));
    }
}