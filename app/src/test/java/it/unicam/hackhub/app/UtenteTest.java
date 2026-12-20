package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovoUtenteDto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.service.UtenteService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class UtenteTest extends BaseTest {

    private Utente utente;
    private UtenteService utenteService;
    private NuovoUtenteDto nuovoUtenteDto;

    @Before public void setUpAttributi() {
        utente = new Utente("Leonardo Ingegneri", "leoinge", "leo@ids.it", "password1234");
        nuovoUtenteDto = new NuovoUtenteDto(
                utente.getNomeCognome(),
                utente.getUsername(),
                utente.getEmail(),
                utente.getPassword()
        );
        utenteService = new UtenteService(utenteRepository);
    }

    @Test public void testaIstanzaUtente() {
        new Utente("Edoardo Riccardi", "edoricca", "mail@posta.it", "password");
    }

    @Test public void testaRegistrazUtente() {
        utenteService.registraUtente(nuovoUtenteDto);

        //username già esistente:
        assertThrows(Exception.class, () -> utenteService.registraUtente(
                new NuovoUtenteDto("Altro Nome", "leoinge", "altra@ids.it", "password1234"))).printStackTrace();

        //email già esistente:
        assertThrows(Exception.class, () -> utenteService.registraUtente(
                new NuovoUtenteDto("Altro Nome", "altrouser", "leo@ids.it", "password1234"))).printStackTrace();
    }

    @Test public void testaCambioPassword() {
        utenteService.cambiaPassword(utente, "password1234", "possward5678");

        //vecchia password errata:
        assertThrows(IllegalArgumentException.class, () ->
                utenteService.cambiaPassword(utente, "password12", "hacker9245")).printStackTrace();

        //nuova password uguale a quella attuale ("possward5678"):
        assertThrows(IllegalArgumentException.class, () ->
                utenteService.cambiaPassword(utente, "possward5678", "possward5678")).printStackTrace();

        //nuova password vuota o nulla:
        assertThrows(Exception.class, () ->
                utenteService.cambiaPassword(utente, "possward5678", "  ")).printStackTrace();
    }
}