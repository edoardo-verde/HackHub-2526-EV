package it.unicam.hackhub.service;

import it.unicam.hackhub.model.stato.StatoHackathonConcluso;
import it.unicam.hackhub.repository.HackathonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Servizio applicativo responsabile dell'aggiornamento periodico o su richiesta
 * degli stati di avanzamento degli hackathon non ancora conclusi, in base alla data corrente.
 */
@Service
@Transactional
public class AggiornamentoStatiService {
    private final HackathonRepository hackathonRepository;
    private final Clock clock;

    /**
     * Costruisce una nuova istanza di {@code AggiornamentoStatiService}.
     *
     * @param hackathonRepository il repository per l'accesso agli hackathon persistiti (non può essere {@code null})
     * @param clock               l'orologio di sistema utilizzato per determinare la data corrente (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public AggiornamentoStatiService(HackathonRepository hackathonRepository, Clock clock){
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
        this.clock = Objects.requireNonNull(clock);
    }

    /**
     * Aggiorna lo stato di tutti gli hackathon non ancora conclusi confrontando le loro
     * scadenze temporali con la data odierna fornita dal {@link Clock}.
     */
    public void aggiornaTutti(){
        LocalDate oggi = LocalDate.now(clock);
        hackathonRepository.findAll().stream()
                .filter(h -> !(h.getStato() instanceof StatoHackathonConcluso))
                .forEach(h -> h.aggiornaStato(oggi));
    }
}
