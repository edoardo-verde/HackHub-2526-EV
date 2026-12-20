package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.service.SegnalazioneService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.LinkedHashMap;

import static org.junit.Assert.assertThrows;

public class SegnalazioneTest extends BaseTest {

    private Utente mentore;
    private Segnalazione segnalazione;
    private SegnalazioneService segnalazioneService;
    private SegnalazioneRepository segnalazioneRepository;

    @Before public void setUpAttributi() {
        mentore = utenteRepository.findByUsername(getMentoreDaLista(0).getUsername()).orElseThrow();
        segnalazioneRepository = creaRepo(SegnalazioneRepository.class, new LinkedHashMap<>(), null);
        segnalazioneService = new SegnalazioneService(segnalazioneRepository, teamRepository, hackathonRepository);

        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));
        hackathon.aggiornaStato(LocalDate.of(2026, 11, 21));

        segnalazione = new Segnalazione(team, mentore, "Codice copiato");
    }

    @Test public void testaIstanzaSegnalazione() {
        new Segnalazione(team, mentore, "Violazione del regolamento");

        //chi segnala non è un mentore dell'hackathon:
        assertThrows(Exception.class, () -> {
            new Segnalazione(team, giudice, "Segnalazione non autorizzata");
        }).printStackTrace();

        //team non iscritto ad alcun hackathon:
        Team teamNonIscritto = new Team("TeamEsterno", getUtenteDalSet(2));
        assertThrows(Exception.class, () -> {
            new Segnalazione(teamNonIscritto, mentore, "Team fuori gara");
        }).printStackTrace();
    }

    @Test public void testaGestioneSegnalazione() {
        //utente diverso dall'organizzatore prova ad accettare:
        assertThrows(Exception.class, () -> {
            segnalazione.accetta(mentore);
        }).printStackTrace();

        //accettazione valida dall'organizzatore:
        segnalazione.accetta(organizzatore);
    }

    @Test public void testaServizioSegnalazioni() {
        segnalazioneService.segnala(
                new NuovaSegnalazioneDto(1L, "Uso di asset non consentiti"),
                mentore);

        //team inesistente:
        assertThrows(Exception.class, () -> {
            segnalazioneService.segnala(
                    new NuovaSegnalazioneDto(999L, "Team fantasma"),
                    mentore);
        }).printStackTrace();
    }
}