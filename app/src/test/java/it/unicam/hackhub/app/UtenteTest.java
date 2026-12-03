package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import it.unicam.hackhub.service.UtenteService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class UtenteTest {

    private Utente utente;
    private UtenteService utenteService;
    private UtenteRepository utenteRepository;

    @Before public void setUpAttributi() {
        utente = new Utente("Leonardo Ingegneri", "leoinge", "leo@ids.it", "password1234");
        utenteRepository = new UtenteRepository();
        utenteService = new UtenteService(utenteRepository);
    }

    @Test public void testaIstanzaUtente() {
        new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password");
        new Utente(null, "edoricca", null, "password");
    }

    @Test public void testaRegistrazUtente() {
        utenteService.registraUtente(utente);
        utenteService.registraUtente(new Utente(null, "edoricca", null, "password"));
    }

    @Test public void testaCambioPassword() {
        utenteService.cambiaPassword(utente, "password1234", "possward5678");

        assertThrows(IllegalArgumentException.class, () -> {
            utenteService.cambiaPassword(utente, "password12", "hacker9245");
        }).printStackTrace();

        assertThrows(IllegalArgumentException.class, () -> {
            utenteService.cambiaPassword(utente, "password1234", "password1234");
        }).printStackTrace();

        assertThrows(Exception.class, () -> {
            utenteService.cambiaPassword(utente, "possward5678", "possward5678"); //TODO indagare
        }).printStackTrace();
    }
}
