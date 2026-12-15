package it.unicam.hackhub.app;

import it.unicam.hackhub.service.AggiornamentoStatiService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class AggiornamentoStatiScheduler {
    private final AggiornamentoStatiService aggiornamentoStati;

    public AggiornamentoStatiScheduler(AggiornamentoStatiService aggiornamentoStati){
        this.aggiornamentoStati = Objects.requireNonNull(aggiornamentoStati);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void allAvvio(){
        aggiornamentoStati.aggiornaTutti();
    }

    @Scheduled(cron = "0 0 0 * * *", zone = "Europe/Rome")
    public void aMezzanotte(){
        aggiornamentoStati.aggiornaTutti();
    }
}
