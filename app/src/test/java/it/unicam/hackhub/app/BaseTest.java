package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.NuovoHackathonDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.hackathon.HackathonBuilder;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.PagamentoRepository;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.repository.UtenteRepository;
import it.unicam.hackhub.service.HackathonService;
import it.unicam.hackhub.service.PagamentoService;
import org.junit.Before;
import org.junit.BeforeClass;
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

public abstract class BaseTest {

    protected Team team;
    protected TeamRepository teamRepository;

    protected Set<Utente> utenti;
    protected UtenteRepository utenteRepository;

    protected Hackathon hackathon;
    protected HackathonRepository hackathonRepository;
    protected HackathonService hackathonService;
    protected HackathonBuilder hackathonBuilder;

    /*protected Pagamento pagamento;
    protected PagamentoService pagamentoService;
    protected PagamentoRepository pagamentoRepository;*/



    @Before public void setUp() {
        utenti = listaUtenti();
        team = creaTeam();

        utenteRepository = new UtenteRepository() {
            @Override public List<Utente> findAll(Sort sort) {return List.of();}
            @Override public Page<Utente> findAll(Pageable pageable) {return null;}
            @Override public <S extends Utente> S save(S entity) {return null;}
            @Override public <S extends Utente> List<S> saveAll(Iterable<S> entities) {return List.of();}
            @Override public Optional<Utente> findById(Long aLong) {return Optional.empty();}
            @Override public boolean existsById(Long aLong) {return false;}
            @Override public List<Utente> findAll() {return List.of();}
            @Override public List<Utente> findAllById(Iterable<Long> longs) {return List.of();}
            @Override public long count() {return 0;}
            @Override public void deleteById(Long aLong) {}
            @Override public void delete(Utente entity) {}
            @Override public void deleteAllById(Iterable<? extends Long> longs) {}
            @Override public void deleteAll(Iterable<? extends Utente> entities) {}
            @Override public void deleteAll() {}
            @Override public void flush() {}
            @Override public <S extends Utente> S saveAndFlush(S entity) {return null;}
            @Override public <S extends Utente> List<S> saveAllAndFlush(Iterable<S> entities) {return List.of();}
            @Override public void deleteAllInBatch(Iterable<Utente> entities) {}
            @Override public void deleteAllByIdInBatch(Iterable<Long> longs) {}
            @Override public void deleteAllInBatch() {}
            @Override public Utente getOne(Long aLong) {return null;}
            @Override public Utente getById(Long aLong) {return null;}
            @Override public Utente getReferenceById(Long aLong) {return null;}
            @Override public <S extends Utente> Optional<S> findOne(Example<S> example) {return Optional.empty();}
            @Override public <S extends Utente> List<S> findAll(Example<S> example) {return List.of();}
            @Override public <S extends Utente> List<S> findAll(Example<S> example, Sort sort) {return List.of();}
            @Override public <S extends Utente> Page<S> findAll(Example<S> example, Pageable pageable) {return null;}
            @Override public <S extends Utente> long count(Example<S> example) {return 0;}
            @Override public <S extends Utente> boolean exists(Example<S> example) {return false;}
            @Override public <S extends Utente, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {return null;}
            @Override public Optional<Utente> findByUsername(String username) {return Optional.empty();}
            @Override public Optional<Utente> findByEmail(String email) {return Optional.empty();}
        };

        hackathonRepository = new HackathonRepository() {
            @Override
            public List<Hackathon> findAll(Sort sort) {
                return List.of();
            }

            @Override
            public Page<Hackathon> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Hackathon> S save(S entity) {
                return null;
            }

            @Override
            public <S extends Hackathon> List<S> saveAll(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public Optional<Hackathon> findById(Long aLong) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Long aLong) {
                return false;
            }

            @Override
            public List<Hackathon> findAll() {
                return List.of();
            }

            @Override
            public List<Hackathon> findAllById(Iterable<Long> longs) {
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
            public void delete(Hackathon entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Long> longs) {

            }

            @Override
            public void deleteAll(Iterable<? extends Hackathon> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Hackathon> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Hackathon> List<S> saveAllAndFlush(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public void deleteAllInBatch(Iterable<Hackathon> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Long> longs) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Hackathon getOne(Long aLong) {
                return null;
            }

            @Override
            public Hackathon getById(Long aLong) {
                return null;
            }

            @Override
            public Hackathon getReferenceById(Long aLong) {
                return null;
            }

            @Override
            public <S extends Hackathon> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Hackathon> List<S> findAll(Example<S> example) {
                return List.of();
            }

            @Override
            public <S extends Hackathon> List<S> findAll(Example<S> example, Sort sort) {
                return List.of();
            }

            @Override
            public <S extends Hackathon> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Hackathon> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Hackathon> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Hackathon, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }

            @Override public List<Hackathon> findByStato(StatoHackathon stato) {return List.of();}
            @Override public List<Hackathon> findByStaff(Utente utente) {return List.of();}

            @Override
            public Hackathon trova(Long id) {
                return HackathonRepository.super.trova(id);
            }
        };

/*
        teamRepository = new TeamRepository() {

            @Override public List<Team> findAll(Sort sort) {return List.of();}
            @Override public Page<Team> findAll(Pageable pageable) {return null;}
            @Override public <S extends Team> S save(S entity) {return null;}
            @Override public <S extends Team> List<S> saveAll(Iterable<S> entities) {return List.of();}
            @Override public Optional<Team> findById(Long aLong) {return Optional.empty();}
            @Override public boolean existsById(Long aLong) {return false;}
            @Override public List<Team> findAll() {return List.of();}
            @Override public List<Team> findAllById(Iterable<Long> longs) {return List.of();}
            @Override public long count() {return 0;}
            @Override public void deleteById(Long aLong) {}
            @Override public void delete(Team entity) {}
            @Override public void deleteAllById(Iterable<? extends Long> longs) {}
            @Override public void deleteAll(Iterable<? extends Team> entities) {}
            @Override public void deleteAll() {}
            @Override public void flush() {}
            @Override public <S extends Team> S saveAndFlush(S entity) {return null;}
            @Override public <S extends Team> List<S> saveAllAndFlush(Iterable<S> entities) {return List.of();}
            @Override public void deleteAllInBatch(Iterable<Team> entities) {}
            @Override public void deleteAllByIdInBatch(Iterable<Long> longs) {}
            @Override public void deleteAllInBatch() {}
            @Override public Team getOne(Long aLong) {return null;}
            @Override public Team getById(Long aLong) {return null;}
            @Override public Team getReferenceById(Long aLong) {return null;}
            @Override public <S extends Team> Optional<S> findOne(Example<S> example) {return Optional.empty();}
            @Override public <S extends Team> List<S> findAll(Example<S> example) {return List.of();}
            @Override public <S extends Team> List<S> findAll(Example<S> example, Sort sort) {return List.of();}
            @Override public <S extends Team> Page<S> findAll(Example<S> example, Pageable pageable) {return null;}
            @Override public <S extends Team> long count(Example<S> example) {return 0;}
            @Override public <S extends Team> boolean exists(Example<S> example) {return false;}
            @Override public <S extends Team, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {return null;}
            @Override public Optional<Team> findByNome(String nome) {return Optional.empty();}
            @Override public Team trova(Long id) {return TeamRepository.super.trova(id);}
        };
*/

        hackathonService = new HackathonService(hackathonRepository, utenteRepository, teamRepository, new Clock() {
            @Override
            public ZoneId getZone() {
                return null;
            }

            @Override
            public Clock withZone(ZoneId zone) {
                return null;
            }

            @Override
            public Instant instant() {
                return null;
            }
        }, null);

        hackathon = hackathonService.creaHackathon(new NuovoHackathonDto(
                "PrimoHackathon",
                "Camerino (MC)",
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 19),
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 12, 1),
                BigDecimal.valueOf(180),
                4,
                "FraGiuliDEV",
                List.of(
                        getMentoreDaLista(0).getUsername(),
                        getMentoreDaLista(1).getUsername(),
                        getMentoreDaLista(2).getUsername()
                )
        ), new Utente("Francesco Giuliani", "FraGiuliDEV", "fra.giuliani@giudici.hackhub.it", "1tfbh!Nc6"));

    }

    public Set<Utente> listaUtenti() {
        return Set.of(
                new Utente("Edoardo Gialli", "edogialli", "edogialli@edoardi.it", "password"),      //Utente 0
                new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),  //Utente 1
                new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"),         //Utente 2
                new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")     //Utente 3
        );
    }

    public Utente getUtenteDalSet(int n) {
        return utenti.stream().skip(n).findFirst().get();
    }

    public Team creaTeam() {
        return new Team("TeamEsempio", getUtenteDalSet(0));
    }

    public Utente getMentoreDaLista(int i) {
        return Set.of(
                new Utente("Pietro Mentoni", "PieMento", "pie.mentoni@staff.hackhub.it", "password"),
                new Utente("Vittorio Mentana", "VitMenta", "vit.mentana@staff.hackhub.it", "ids2526"),
                new Utente("Alice Mengoni", "AliMengo", "ali.mengoni@staff.hackhub.it", "wordpass")
        ).stream().skip(i).findFirst().get();
    }

    //new Utente("Francesco Giuliani", "FraGiuliDEV", "fra.giuliani@giudici.hackhub.it", "1tfbh!Nc6"),
}
