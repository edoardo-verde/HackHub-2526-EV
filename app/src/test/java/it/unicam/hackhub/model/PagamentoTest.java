package it.unicam.hackhub.model;

import org.junit.Before;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.fail;

public class PagamentoTest {

    /*protected Pagamento pagamento;

    @Before public void preparaPagamento() {
        pagamento = new Pagamento(creaTeam(), 157.98, "PayPal", "adfg@mail.com");
    }*/
    @Test public void testaPagamentoGenerico() {
        Pagamento pagamento1 = new Pagamento(creaTeam(), 157.98, "PayPal", "adfg@mail.com");
    }

    @Test public void testaPagamentoRealistico () {
        fail("Da realizzare.");
    }

    public Team creaTeam() {
        String nomeTeam = "PrimoTeam";
        Set<Utente> membriTeam = new HashSet<>();
        membriTeam.add(new Utente("Riccardo Gialli", "edogialli", "edogialli@edoardi.it", "password"));
        membriTeam.add(new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"));
        membriTeam.add(new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"));
        membriTeam.add(new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26"));

        return new Team(nomeTeam, membriTeam);
    }

    /*public Pagamento datiPagamento() {
        return new Pagamento(creaTeam(), 157.98, "PayPal", "adfg@mail.com");
    }

    public void pagamentoTestSuccesso() {
        System.out.println("IL PAGAMENTO FUNZIONA SENZA ERRORI");
    }*/
}
