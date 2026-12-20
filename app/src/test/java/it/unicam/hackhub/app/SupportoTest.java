package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovaCallDto;
import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.repository.CallRepository;
import it.unicam.hackhub.repository.RichiestaSupportoRepository;
import it.unicam.hackhub.service.SupportoService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;

import static org.junit.Assert.assertThrows;

public class SupportoTest extends BaseTest {

    private RichiestaSupporto richiestaSupporto;
    private SupportoService supportoService;
    private RichiestaSupportoRepository richiestaRepository;
    private CallRepository callRepository;

    @Before public void setUpAttributi() {
        richiestaRepository = creaRepo(RichiestaSupportoRepository.class, new LinkedHashMap<>(), null);
        callRepository = creaRepo(CallRepository.class, new LinkedHashMap<>(), null);

        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));
        hackathon.aggiornaStato(LocalDate.of(2026, 11, 21));

        richiestaSupporto = new RichiestaSupporto(getUtenteDalSet(0), "Problema con il deploy del backend");
    }

    @Test public void testaRichiestaSupporto() {
        new RichiestaSupporto(getUtenteDalSet(0), "Dubbio sulle regole di consegna");

        //utente senza team:
        assertThrows(Exception.class, () -> {
            new RichiestaSupporto(getUtenteDalSet(3), "Aiuto generico");
        }).printStackTrace();

        //descrizione vuota o null:
        assertThrows(Exception.class, () -> {
            new RichiestaSupporto(getUtenteDalSet(0), "   ");
        }).printStackTrace();
    }
}