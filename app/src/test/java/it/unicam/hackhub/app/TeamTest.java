package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.service.TeamService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.assertThrows;

public class TeamTest extends BaseTest {

    private TeamService teamService;

    @Before public void setUpAttributi() {
        teamService = new TeamService(teamRepository);
    }

    @Test public void testaIstanzaTeam() {
        new Team("TeamTest2", getUtenteDalSet(1));

        assertThrows(Exception.class, () -> new Team("TeamSenzaCapo", null)).printStackTrace();

        //fondatore già in un team:
        assertThrows(Exception.class, () -> new Team("TeamDoppio", getUtenteDalSet(0))).printStackTrace();
    }

    @Test public void testaAggiuntaUtente() {
        assertThrows(Exception.class, () -> team.aggiungiUtente(getUtenteDalSet(0))).printStackTrace();
        assertThrows(Exception.class, () -> team.aggiungiUtente(null)).printStackTrace();

        for (int i = 1; i <= 3; i++) {
            team.aggiungiUtente(getUtenteDalSet(i));
        }
    }

    @Test public void testaEliminazUtente() {
        team.aggiungiUtente(getUtenteDalSet(3));
        team.eliminaUtente(getUtenteDalSet(3));

        //utente non presente nel team:
        assertThrows(Exception.class, () -> team.eliminaUtente(getUtenteDalSet(2))).printStackTrace();
    }

    @Test public void testaModificaTeamImpegnato() {
        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));

        assertThrows(Exception.class, () -> team.aggiungiUtente(getUtenteDalSet(1))).printStackTrace();
        assertThrows(Exception.class, () -> team.eliminaUtente(getUtenteDalSet(0))).printStackTrace();
        assertThrows(Exception.class, () -> teamService.abbandonaTeam(getUtenteDalSet(0))).printStackTrace();
    }

    @Test public void testaServizioCreazTeam() {
        teamService.creaTeam(new NuovoTeamDto("TeamTest4"), getUtenteDalSet(2));

        //utente già in un team:
        assertThrows(Exception.class, () ->
                teamService.creaTeam(new NuovoTeamDto("TeamTest5"), getUtenteDalSet(2))).printStackTrace();

        //team già esistente:
        assertThrows(Exception.class, () ->
                teamService.creaTeam(new NuovoTeamDto("TeamTest4"), getUtenteDalSet(3))).printStackTrace();
    }

    @Test public void testaAbbandonoTeam() {
        teamService.creaTeam(new NuovoTeamDto("TeamTest6"), getUtenteDalSet(2));

        teamService.abbandonaTeam(getUtenteDalSet(0));

        //utente già uscito:
        assertThrows(Exception.class, () -> teamService.abbandonaTeam(getUtenteDalSet(0))).printStackTrace();

        //utente mai stato in un team:
        assertThrows(Exception.class, () -> teamService.abbandonaTeam(getUtenteDalSet(3))).printStackTrace();
    }
}