package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.service.TeamService;
import org.junit.Before;
import org.junit.Test;

import java.util.Set;

import static org.junit.Assert.assertThrows;

public class TeamTest extends BaseTest {

    private TeamService teamService;
    private TeamRepository teamRepository;

    @Before public void setUpAttributi() {
        teamRepository = new TeamRepository();
        teamService = new TeamService(teamRepository, utenteRepository);
    }

    //Team
    @Test public void testaIstanzaTeam() {
        new Team("TeamTest2", getUtenteDalSet(0));
        new Team("TeamTest3", utenti);
    }

    @Test public void testaAggiuntaUtente() {
        for(int i=0; i<3; i++) {
            team.aggiungiUtente(getUtenteDalSet(i));
        }
    }

    @Test public void testaEliminazUtente() {
        team.eliminaUtente(getUtenteDalSet(3));
    }

    //TeamService
    @Test public void testaServizioCreazTeam() {
        teamService.creaTeam(new NuovoTeamDto("TeamTest4"),  getUtenteDalSet(2));

        assertThrows(Exception.class, () -> {
            teamService.creaTeam(new NuovoTeamDto("TeamTest5"),  getUtenteDalSet(2));
        }).printStackTrace();

    }

    @Test public void testaAbbandonoTeam() {    //L'Utente 0 edogialli abbandona team
        teamService.abbandonaTeam(getUtenteDalSet(0));
    }

    @Test public void testaCambioTeam() {       //Cambia team all'Utente 1 leobianchi
        //teamService.cambioTeam(getUtenteDalSet(1), new Team("TeamCambio"));
    }

    /*public Set<Utente> listaUtenti() {
        return Set.of(
            new Utente("Edoardo Gialli", "edogialli", "edogialli@edoardi.it", "password"),      //Utente 0
            new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),  //Utente 1
            new Utente(null, null, null, null),                                                 //Utente 2
            new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")     //Utente 3
        );
    }

    public Utente getUtenteDalSet(int n) {
        return utenti.stream().skip(n).findFirst().get();
    }*/

}

//assertThrows(Exception.class, () -> {}).printStackTrace();
