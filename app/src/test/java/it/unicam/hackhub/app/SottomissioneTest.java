package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.NuovaSottomissioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.SottomissioneRepository;
import it.unicam.hackhub.service.SottomissioneService;
import org.junit.Before;
import org.junit.Test;

public class SottomissioneTest {

    private Sottomissione sottomissione;
    private SottomissioneService sottomissioneService;
    private SottomissioneRepository sottomissioneRepository;

    @Before public void setUpAttributi() {
        sottomissione = new Sottomissione("SottomissioneTest1", new Team("TeamTest"));
        sottomissioneRepository = new SottomissioneRepository();
        sottomissioneService = new SottomissioneService(sottomissioneRepository, new HackatonRepository());
    }

    @Test public void testaSottomissione() {
        new Sottomissione("SottomissioneTest2", new Team("TeamTest"));
    }

    @Test public void testaInvioSottomissione() {
        sottomissioneService.invia(
                (long) 1,
                new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password"),
                new NuovaSottomissioneDto((long) 1, "1234"));
    }

    @Test public void testaAggiornamentoSottomissione() {
        sottomissioneService.aggiorna(
                (long) 1,
                new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password"),
                new NuovaSottomissioneDto((long) 1, "1234"));
    }

    @Test public void testaGetSottomissioneHackathon() {
        sottomissioneService.getSottomissioniByHackathon(
                (long) 1,
                new Utente("Giuseppe Bianchi", "giubianchi", "mail.ids@hackhub.org", "paword"));
    }
}
