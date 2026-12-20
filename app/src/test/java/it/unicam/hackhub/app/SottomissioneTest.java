package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovaSottomissioneDto;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.service.SottomissioneService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class SottomissioneTest extends BaseTest {

    private SottomissioneService sottomissioneService;

    @Before public void setUpAttributi() {
        sottomissioneService = new SottomissioneService(hackathonRepository);
    }

    @Test public void testaSottomissione() {
        new Sottomissione("SottomissioneTest2", team, "https://github.com/hackhub/demo");
    }

    @Test public void testaInvioSottomissione() {
        NuovaSottomissioneDto dto = new NuovaSottomissioneDto("Sottomissione1", "https://github.com/hackhub/demo");

        //utente senza team:
        assertThrows(Exception.class, () -> sottomissioneService.invia(1L, getUtenteDalSet(3), dto)).printStackTrace();

        //team non iscritto ad alcun hackathon:
        assertThrows(Exception.class, () -> sottomissioneService.invia(1L, getUtenteDalSet(0), dto)).printStackTrace();
    }

    @Test public void testaAggiornamentoSottomissione() {
        NuovaSottomissioneDto dto = new NuovaSottomissioneDto("Sottomissione1", "https://github.com/hackhub/demo");

        //id hackathon inesistente:
        assertThrows(Exception.class, () -> sottomissioneService.aggiorna(999L, getUtenteDalSet(0), dto)).printStackTrace();

        //utente senza team su hackathon esistente 1L:
        assertThrows(Exception.class, () -> sottomissioneService.aggiorna(1L, getUtenteDalSet(3), dto)).printStackTrace();
    }
}