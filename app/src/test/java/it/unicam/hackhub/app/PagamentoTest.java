package it.unicam.hackhub.app;

import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.integration.pagamento.SistemaPagamento;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.repository.PagamentoRepository;
import it.unicam.hackhub.service.PagamentoService;
import org.junit.Before;
import org.junit.Test;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

import static org.junit.Assert.assertThrows;

public class PagamentoTest extends BaseTest {

    protected Pagamento pagamento;
    protected PagamentoService pagamentoService;
    protected PagamentoRepository pagamentoRepository;

    @Before public void setUpAttributi() {
        pagamentoRepository = new PagamentoRepository() {
            @Override
            public List<Pagamento> findAll(Sort sort) {
                return List.of();
            }

            @Override
            public Page<Pagamento> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Pagamento> S save(S entity) {
                return null;
            }

            @Override
            public <S extends Pagamento> List<S> saveAll(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public Optional<Pagamento> findById(Long aLong) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Long aLong) {
                return false;
            }

            @Override
            public List<Pagamento> findAll() {
                return List.of();
            }

            @Override
            public List<Pagamento> findAllById(Iterable<Long> longs) {
                return List.of();
            }

            @Override
            public long count() {
                return 0;
            }

            @Override
            public void deleteById(Long aLong) {

            }

            @Override
            public void delete(Pagamento entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Long> longs) {

            }

            @Override
            public void deleteAll(Iterable<? extends Pagamento> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Pagamento> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Pagamento> List<S> saveAllAndFlush(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public void deleteAllInBatch(Iterable<Pagamento> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Long> longs) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Pagamento getOne(Long aLong) {
                return null;
            }

            @Override
            public Pagamento getById(Long aLong) {
                return null;
            }

            @Override
            public Pagamento getReferenceById(Long aLong) {
                return null;
            }

            @Override
            public <S extends Pagamento> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Pagamento> List<S> findAll(Example<S> example) {
                return List.of();
            }

            @Override
            public <S extends Pagamento> List<S> findAll(Example<S> example, Sort sort) {
                return List.of();
            }

            @Override
            public <S extends Pagamento> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Pagamento> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Pagamento> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Pagamento, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }

            @Override
            public Set<Pagamento> findByHackathon(Hackathon hackathon) {
                return Set.of();
            }
        };
        pagamentoService = new PagamentoService(pagamentoRepository, new SistemaPagamento() {
            @Override
            public String eroga(DatiPagamento beneficiario, BigDecimal importo, String causale) {
                return "";
            }
        }, new Clock() {
            @Override public ZoneId getZone() {return null;}
            @Override public Clock withZone(ZoneId zone) {return null;}
            @Override public Instant instant() {return null;}});

        pagamento = new Pagamento(hackathon, LocalDate.of(2026, 12, 2).atStartOfDay());
    }

    /*@Test public void testaDatiPagamento() {
        new Pagamento();
        new Pagamento(team, 110.49, "Bonifico Bancario", "IT01ABCD12345678EFG");

        //System.out.println(pagamento.getId()+" "+pagamento.getTeamVincitore()+" "+pagamento.getImportoVincita()+" "+pagamento.getMetodoPagamento()+" "+pagamento.getCoordinata());

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(team, 210.02, "People", "ids@mail.com");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(team, 240.07, "PayPal", null);
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(team, 220.02, "PayPal", "idsmail.com");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(team, 189.02, "Bonifacio Bancario", "IT01AFCD12347699978JKFHG");
        }).printStackTrace();

        assertThrows(PagamentoFallitoException.class, () -> {
            new Pagamento(team, 149.33, "Bonifico Bancario", "IT0A919234");
        }).printStackTrace();
    }*/

/*
    @Test public void testaServizioPagamento() {
        pagamentoService.eseguiPagamento(this.pagamento);
    }
*/

/*public Team creaTeam() {
        return new Team("TeamEsempio", Set.of(
                new Utente("Riccardo Gialli", "edogialli", "edogialli@edoardi.it", "password"),
                new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),
                new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"),
                new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")
        ));
    }*/

}
