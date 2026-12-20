package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovoHackathonDto;
import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.Pagamento;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertThrows;

public class PagamentoTest extends BaseTest {

    protected Pagamento pagamento;
    private Hackathon hackathon2;

    @Before public void setUpAttributi() throws Exception {
        hackathon2 = hackathonService.creaHackathon(new NuovoHackathonDto(
                "HackathonSenzaVincitore",
                "Camerino (MC)",
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 19),
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 12, 1),
                BigDecimal.valueOf(180),
                4,
                giudice.getUsername(),
                List.of(getMentoreDaLista(0).getUsername()),
                "Ci sono delle regole."
        ), organizzatore);

        //iscrizione team con stato IN_ISCRIZIONE:
        hackathon.iscriviTeam(team, LocalDate.of(2026, 11, 2));

        //avvio competizione (stato IN_CORSO) e invio sottomissione:
        hackathon.aggiornaStato(LocalDate.of(2026, 11, 21));
        Sottomissione sottomissione = new Sottomissione("ProgettoFinale", team, "https://github.com/hackhub/demo");
        Field idField = Entita.class.getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(sottomissione, 1L);
        hackathon.inviaSottomissione(getUtenteDalSet(0), sottomissione);

        //fine competizione (stato IN_VALUTAZIONE) e valutazione del giudice:
        hackathon.aggiornaStato(LocalDate.of(2026, 12, 2));
        hackathon.valutaSottomissione(giudice, sottomissione.getId(), new Valutazione("Ottimo lavoro", 9));

        //proclamazione vincitore:
        hackathon.proclamaTeamVincitore(team, organizzatore);

        pagamento = new Pagamento(hackathon, LocalDate.of(2026, 12, 2).atStartOfDay());
    }

    @Test public void testaIstanzaPagamento() {
        assertThrows(Exception.class, () -> {
            new Pagamento(hackathon2, LocalDate.of(2026, 12, 2).atStartOfDay());
        }).printStackTrace();

        assertThrows(Exception.class, () -> {
            new Pagamento(null, LocalDate.of(2026, 12, 2).atStartOfDay());
        }).printStackTrace();
    }

    @Test public void testaSegnaErogato() {
        pagamento.segnaErogato("TX-001");

        assertThrows(Exception.class, () -> {
            pagamento.segnaErogato("TX-002");
        }).printStackTrace();
    }

    @Test public void testaServizioPagamento() {
        pagamentoService.erogaPremio(hackathon);
    }
}