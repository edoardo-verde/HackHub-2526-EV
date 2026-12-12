package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Valutazione;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class ValutazioneTest extends BaseTest {

    Valutazione valutazione;

    @Test
    public void testaValutazione() {
        new Valutazione("Ottimo lavoro. Il codice è coerente e coeso", 9);

        assertThrows(Exception.class, () -> {
            new Valutazione("Il codice è eccellente, merita più di 10.", 740);
        }).printStackTrace();
    }
}
