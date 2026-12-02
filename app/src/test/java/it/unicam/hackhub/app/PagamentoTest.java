package it.unicam.hackhub.app;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.model.*;
import it.unicam.hackhub.repository.PagamentoRepository;
import it.unicam.hackhub.service.PagamentoService;

import org.junit.Before;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class PagamentoTest {

    private Pagamento pagamento;
    private PagamentoService pagamentoService;
    private PagamentoRepository pagamentoRepository;
    private Team teamEsempio;

    @Before public void setUpAttributi() {
        pagamentoRepository = new PagamentoRepository();
        pagamentoService = new PagamentoService(pagamentoRepository);
        teamEsempio = creaTeam();

        pagamento = new Pagamento(teamEsempio, 157.98, "PayPal", "adfg@mail.com");
    }

    @Test public void testaDatiPagamentoGiusto() {
        new Pagamento(teamEsempio, 157.98, "PayPal", "adfg@mail.com");
        new Pagamento(teamEsempio, 110.49, "Bonifico Bancario", "IT01ABCD12345678EFG");

        System.out.println(pagamento.getId()+" "+pagamento.getTeamVincitore()+" "+pagamento.getImportoVincita()+" "+pagamento.getMetodoPagamento()+" "+pagamento.getCoordinata());
    }

    @Test public void testaDatiPagamentoSbagliato() {
        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(teamEsempio, 210.02, "People", "ids@mail.com");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(teamEsempio, 240.07, "PayPal", null);
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(teamEsempio, 220.02, "PayPal", "idsmail.com");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(teamEsempio, 189.02, "Bonifacio Bancario", "IT01AFCD12347699978JKFHG");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(teamEsempio, 149.33, "Bonifico Bancario", "IT0A919234");
        }).printStackTrace();


    }

    @Test public void testaServizioPagamento() {
        pagamentoService.eseguiPagamento(pagamento);
    }

    public Team creaTeam() {
        String nomeTeam = "TeamEsempio";
        Set<Utente> membriTeam = new HashSet<>();
        membriTeam.add(new Utente("Riccardo Gialli", "edogialli", "edogialli@edoardi.it", "password"));
        membriTeam.add(new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"));
        membriTeam.add(new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"));
        membriTeam.add(new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26"));

        return new Team(nomeTeam, membriTeam);
    }
}
