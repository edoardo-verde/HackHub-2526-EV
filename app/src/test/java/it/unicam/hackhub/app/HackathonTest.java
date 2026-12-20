package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovoHackathonDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.HackathonBuilder;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertThrows;

public class HackathonTest extends BaseTest {

    @Before public void setUpAttributi() {
        hackathonBuilder = creaBuilder();
    }

    private HackathonBuilder creaBuilder() {
        HackathonBuilder builder = new HackathonBuilder()
                .setNome("PrimoHackathon")
                .setLuogo("Camerino (MC)")
                .setInizioIscrizioni(LocalDate.of(2026, 11, 1))
                .setScadenzaIscrizioni(LocalDate.of(2026, 11, 19))
                .setDataInizio(LocalDate.of(2026, 11, 20))
                .setDataFine(LocalDate.of(2026, 12, 1))
                .setPremioInDenaro(BigDecimal.valueOf(180))
                .setDimensioneMaxTeam(4)
                .setGiudice(giudice)
                .setOrganizzatore(organizzatore);
        for (int i = 0; i < 3; i++) {
            builder.addMentore(getMentoreDaLista(i));
        }
        return builder;
    }

    @Test public void testaIscrizioneTeam() {
        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));

        //team già impegnato in un hackathon:
        assertThrows(Exception.class, () ->
                hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 3))
        ).printStackTrace();

        //prima dell'inizio iscrizioni:
        assertThrows(Exception.class, () ->
                hackathon.iscriviTeam(new Team("TeamAnticipato", getUtenteDalSet(1)), LocalDate.of(2026, 10, 28))
        ).printStackTrace();
    }

    @Test public void testaIscrizioneTeamOltreDimensioneMax() {
        Team teamTroppoGrande = new Team("TeamGrande", new Utente("U1", "u1", "u1@hack.it", "pass1"));
        teamTroppoGrande.aggiungiUtente(new Utente("U2", "u2", "u2@hack.it", "pass2"));
        teamTroppoGrande.aggiungiUtente(new Utente("U3", "u3", "u3@hack.it", "pass3"));
        teamTroppoGrande.aggiungiUtente(new Utente("U4", "u4", "u4@hack.it", "pass4"));
        teamTroppoGrande.aggiungiUtente(new Utente("U5", "u5", "u5@hack.it", "pass5"));

        assertThrows(Exception.class, () ->
                hackathon.iscriviTeam(teamTroppoGrande, LocalDate.of(2026, 11, 5))
        ).printStackTrace();
    }

    @Test public void testaBuilder() {
        //data fine prima di data inizio:
        assertThrows(Exception.class, () -> creaBuilder()
                .setDataFine(LocalDate.of(2026, 11, 15))
                .build()
        ).printStackTrace();

        //scadenza iscrizioni prima dell'inizio iscrizioni:
        assertThrows(Exception.class, () -> creaBuilder()
                .setScadenzaIscrizioni(LocalDate.of(2026, 10, 31))
                .build()
        ).printStackTrace();

        //premio negativo o zero:
        assertThrows(Exception.class, () -> creaBuilder()
                .setPremioInDenaro(BigDecimal.valueOf(-50))
                .build()
        ).printStackTrace();

        //dimensione max team non valida:
        assertThrows(Exception.class, () -> creaBuilder()
                .setDimensioneMaxTeam(0)
                .build()
        ).printStackTrace();

        //giudice inserito anche come mentore:
        assertThrows(Exception.class, () -> creaBuilder()
                .addMentore(giudice)
                .build()
        ).printStackTrace();

        //nessun mentore assegnato:
        assertThrows(Exception.class, () -> {
                    new HackathonBuilder()
                            .setNome("NoMentori")
                            .setLuogo("Camerino")
                            .setInizioIscrizioni(LocalDate.of(2026, 11, 1))
                            .setScadenzaIscrizioni(LocalDate.of(2026, 11, 19))
                            .setDataInizio(LocalDate.of(2026, 11, 20))
                            .setDataFine(LocalDate.of(2026, 12, 1))
                            .setPremioInDenaro(BigDecimal.valueOf(100))
                            .setDimensioneMaxTeam(4)
                            .setGiudice(giudice)
                            .setOrganizzatore(organizzatore)

                            .build();
        }).printStackTrace();
    }

    @Test public void testaCreaHackathonStaffInesistente() {
        assertThrows(Exception.class, () ->
                hackathonService.creaHackathon(new NuovoHackathonDto(
                        "HackBug",
                        "Camerano",
                        LocalDate.of(2026, 11, 1),
                        LocalDate.of(2026, 11, 19),
                        LocalDate.of(2026, 11, 20),
                        LocalDate.of(2026, 12, 1),
                        BigDecimal.valueOf(100),
                        4,
                        "usernameInesistente",
                        List.of(getMentoreDaLista(0).getUsername()),
                        "Ci sono delle regole."
                ), organizzatore)
        ).printStackTrace();
    }

    @Test public void testaProclamazione() {
        assertThrows(Exception.class, () ->
                hackathon.proclamaTeamVincitore(team, giudice)
        ).printStackTrace();

        assertThrows(Exception.class, () ->
                hackathon.proclamaTeamVincitore(team, organizzatore)
        ).printStackTrace();

        //Eliminazione team non iscritto o chiamata da non organizzatore:
        assertThrows(Exception.class, () ->
                hackathon.eliminaTeam(team)
        ).printStackTrace();
    }
}