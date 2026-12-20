package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Valutazione;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class ValutazioneTest extends BaseTest {

    @Test public void testaValutazione() {
        new Valutazione("No.", 0);
        new Valutazione("Ottimo lavoro. Il codice è coerente e coeso.", 9);
        new Valutazione("Perfetto.", 10);

        assertThrows(Exception.class, () ->
                new Valutazione("Troppo alto.", 740)).printStackTrace();
        assertThrows(Exception.class, () ->
                new Valutazione("Appena oltre.", 11)).printStackTrace();
        assertThrows(Exception.class, () ->
                new Valutazione("Negativo.", -1)).printStackTrace();
    }
}