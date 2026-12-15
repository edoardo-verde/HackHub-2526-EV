package it.unicam.hackhub.app;

import org.junit.Before;
import org.junit.Test;

public class ProveTest {

    private int numeretto;

    @Before public void setUp() {
        numeretto = 920;
    }

    @Test public void testaNumeretto() {
        numeretto = 400;
        System.out.println(numeretto);

        this.numeretto = 397;
        System.out.println(this.numeretto+" , "+numeretto);
    }

    @Test public void testaNum2() {
        System.out.println(numeretto);
    }

    public void setNumeretto(int numeretto) {
        this.numeretto = numeretto;
    }
}
