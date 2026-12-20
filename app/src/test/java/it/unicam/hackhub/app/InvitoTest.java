package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.repository.InvitoRepository;
import it.unicam.hackhub.service.InvitoService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.LinkedHashMap;

import static org.junit.Assert.assertThrows;

public class InvitoTest extends BaseTest {

    private Invito invito;
    private InvitoService invitoService;
    private InvitoRepository invitoRepository;

    @Before public void setUpAttributi() {
        invitoRepository = creaRepo(InvitoRepository.class, new LinkedHashMap<>(), null);
        invitoService = new InvitoService(invitoRepository, utenteRepository);
        invito = new Invito(getUtenteDalSet(0), getUtenteDalSet(1));
    }

    @Test public void testaIstanzaInvito() {
        new Invito(getUtenteDalSet(0), getUtenteDalSet(2));

        //mittente senza team:
        assertThrows(Exception.class, () -> {
            new Invito(getUtenteDalSet(2), getUtenteDalSet(3));
        }).printStackTrace();

        //parametri nulli:
        assertThrows(Exception.class, () -> {
            new Invito(null, getUtenteDalSet(2));
        }).printStackTrace();
    }

    @Test public void testaAccettazioneInvito() {
        //utente diverso dal destinatario prova ad accettare:
        assertThrows(Exception.class, () -> {
            invito.accettaInvito(getUtenteDalSet(2));
        }).printStackTrace();

        //accettazione valida:
        invito.accettaInvito(getUtenteDalSet(1));

        //invito già accettato, non più pendente:
        assertThrows(Exception.class, () -> {
            invito.accettaInvito(getUtenteDalSet(1));
        }).printStackTrace();
    }

    @Test public void testaRifiutoInvito() {
        Invito invitoDaRifiutare = new Invito(getUtenteDalSet(0), getUtenteDalSet(2));

        //utente sbagliato:
        assertThrows(Exception.class, () -> {
            invitoDaRifiutare.rifiutaInvito(getUtenteDalSet(3));
        }).printStackTrace();

        invitoDaRifiutare.rifiutaInvito(getUtenteDalSet(2));

        //invito già rifiutato:
        assertThrows(Exception.class, () -> {
            invitoDaRifiutare.rifiutaInvito(getUtenteDalSet(2));
        }).printStackTrace();
    }

    @Test public void testaInvitoConTeamImpegnato() {
        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));

        //team iscritto a un hackathon attivo non può accettare nuovi membri:
        assertThrows(Exception.class, () -> {
            invito.accettaInvito(getUtenteDalSet(1));
        }).printStackTrace();
    }

    @Test public void testaServizioInviti() {
        invitoService.invita(getUtenteDalSet(3).getUsername(), getUtenteDalSet(0));
        invitoService.accettaInvito(1L, getUtenteDalSet(3));

        //username inesistente:
        assertThrows(Exception.class, () -> {
            invitoService.invita("utenteInesistente", getUtenteDalSet(0));
        }).printStackTrace();

        //id invito inesistente:
        assertThrows(Exception.class, () -> {
            invitoService.accettaInvito(999L, getUtenteDalSet(2));
        }).printStackTrace();
    }
}