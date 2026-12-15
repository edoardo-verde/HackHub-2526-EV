package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovaSottomissioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.service.SottomissioneService;
import org.junit.Before;
import org.junit.Test;

public class SottomissioneTest extends BaseTest {

    private Sottomissione sottomissione;
    private SottomissioneService sottomissioneService;
    //private SottomissioneRepository sottomissioneRepository;

    @Before public void setUpAttributi() {
        sottomissione = new Sottomissione("SottomissioneTest1", new Team("TeamTest", getUtenteDalSet(1)), "1234");
        //sottomissioneRepository = new SottomissioneRepository();
        sottomissioneService = new SottomissioneService(new HackathonRepository());
    }

    @Test public void testaSottomissione() {
        new Sottomissione("SottomissioneTest2", team, "1234");
    }

    @Test public void testaInvioSottomissione() {
        sottomissioneService.invia(
                new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password"),
                new NuovaSottomissioneDto("Sottomissione1", "1234"));
    }

    @Test public void testaAggiornamentoSottomissione() {
        sottomissioneService.aggiorna(
                (long) 1,
                new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password"),
                new NuovaSottomissioneDto("Sottomissione1", "1234"));
    }

    @Test public void testaGetSottomissioneHackathon() {
        /*sottomissioneService.getSottomissioniByHackathon(
                (long) 1,
                new Utente("Giuseppe Bianchi", "giubianchi", "mail.ids@hackhub.org", "paword"));*/
    }
}
