package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.request.NuovoHackathonDto;
import it.unicam.hackhub.integration.pagamento.SistemaPagamento;
import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.hackathon.HackathonBuilder;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.PagamentoRepository;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.repository.UtenteRepository;
import it.unicam.hackhub.service.HackathonService;
import it.unicam.hackhub.service.PagamentoService;
import org.junit.Before;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

public abstract class BaseTest {

    protected Clock clock;

    protected Team team;
    protected TeamRepository teamRepository;

    protected Set<Utente> utenti;
    protected Utente giudice;
    protected Utente organizzatore;
    protected UtenteRepository utenteRepository;

    protected Hackathon hackathon;
    protected HackathonRepository hackathonRepository;
    protected HackathonService hackathonService;
    protected HackathonBuilder hackathonBuilder;

    protected PagamentoService pagamentoService;
    protected PagamentoRepository pagamentoRepository;

    @Before public void setUp() {
        clock = Clock.fixed(Instant.parse("2026-11-02T10:00:00Z"), ZoneId.of("Europe/Rome"));

        Map<Long, Utente> utentiDb = new LinkedHashMap<>();
        Map<Long, Team> teamDb = new LinkedHashMap<>();
        Map<Long, Hackathon> hackathonDb = new LinkedHashMap<>();
        Map<Long, Pagamento> pagamentiDb = new LinkedHashMap<>();

        utenteRepository = creaRepo(UtenteRepository.class, utentiDb, (m, args) -> switch (m.getName()) {
            case "findByUsername" -> utentiDb.values().stream()
                    .filter(u -> Objects.equals(u.getUsername(), args[0])).findFirst();
            case "findByEmail" -> utentiDb.values().stream()
                    .filter(u -> Objects.equals(u.getEmail(), args[0])).findFirst();
            default -> null;
        });

        teamRepository = creaRepo(TeamRepository.class, teamDb, (m, args) -> switch (m.getName()) {
            case "findByNome" -> teamDb.values().stream()
                    .filter(t -> Objects.equals(t.getNome(), args[0])).findFirst();
            default -> null;
        });

        hackathonRepository = creaRepo(HackathonRepository.class, hackathonDb, (m, args) -> List.of());

        pagamentoRepository = creaRepo(PagamentoRepository.class, pagamentiDb, (m, args) ->
                pagamentiDb.values().stream()
                        .filter(p -> Objects.equals(p.getHackathon(), args[0]))
                        .collect(Collectors.toSet()));

        SistemaPagamento sistemaPagamento = (beneficiario, importo, causale) -> "TX-TEST-001";
        pagamentoService = new PagamentoService(pagamentoRepository, sistemaPagamento, clock);
        hackathonService = new HackathonService(hackathonRepository, utenteRepository, teamRepository, clock, pagamentoService);

        utenti = listaUtenti();
        utenti.forEach(utenteRepository::save);

        giudice = utenteRepository.save(
                new Utente("Francesco Giuliani", "FraGiuliDEV", "fra.giuliani@giudici.hackhub.it", "1tfbh!Nc6"));
        organizzatore = utenteRepository.save(
                new Utente("Giuseppe Vinci", "GiusVinORG", "gius.vinci@eventi.hackhub.it", "2klo!N2a"));
        for (int i = 0; i < 3; i++) {
            utenteRepository.save(getMentoreDaLista(i));
        }

        team = teamRepository.save(creaTeam());

        hackathon = hackathonService.creaHackathon(new NuovoHackathonDto(
                "PrimoHackathon",
                "Camerino (MC)",
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 19),
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 12, 1),
                BigDecimal.valueOf(180),
                4,
                giudice.getUsername(),
                List.of(
                        getMentoreDaLista(0).getUsername(),
                        getMentoreDaLista(1).getUsername(),
                        getMentoreDaLista(2).getUsername()
                ),
                "Ci sono delle regole."
        ), organizzatore);
    }

    public Set<Utente> listaUtenti() {
        return new LinkedHashSet<>(List.of(
                new Utente("Edoardo Gialli", "edogialli", "edogialli@edoardi.it", "password"),      //Utente 0
                new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),  //Utente 1
                new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"),         //Utente 2
                new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")     //Utente 3
        ));
    }

    public Utente getUtenteDalSet(int n) {
        return utenti.stream().skip(n).findFirst().get();
    }

    public Team creaTeam() {
        return new Team("TeamEsempio", getUtenteDalSet(0));
    }

    public Utente getMentoreDaLista(int i) {
        return List.of(
                new Utente("Pietro Mentoni", "PieMento", "pie.mentoni@staff.hackhub.it", "password"),
                new Utente("Vittorio Mentana", "VitMenta", "vit.mentana@staff.hackhub.it", "ids2526"),
                new Utente("Alice Mengoni", "AliMengo", "ali.mengoni@staff.hackhub.it", "wordpass")
        ).get(i);
    }

    @SuppressWarnings("unchecked")
    protected <R, E> R creaRepo(Class<R> repoClass, Map<Long, E> db, BiFunction<Method, Object[], Object> extra) {
        AtomicLong seq = new AtomicLong(1);
        return (R) Proxy.newProxyInstance(repoClass.getClassLoader(), new Class<?>[]{repoClass}, (proxy, method, args) ->
                switch (method.getName()) {
                    case "save", "saveAndFlush" -> {
                        E entity = (E) args[0];
                        Long id = assegnaId(entity, seq);
                        db.put(id, entity);
                        yield entity;
                    }
                    case "findById" -> Optional.ofNullable(db.get(args[0]));
                    case "existsById" -> db.containsKey(args[0]);
                    case "findAll" -> new ArrayList<>(db.values());
                    case "count" -> (long) db.size();
                    case "deleteById" -> { db.remove(args[0]); yield null; }
                    case "delete" -> { db.values().remove(args[0]); yield null; }
                    case "deleteAll" -> { db.clear(); yield null; }
                    case "trova" -> Optional.ofNullable(db.get(args[0]))
                            .orElseThrow(() -> new NoSuchElementException("Elemento non trovato: " + args[0]));
                    case "toString" -> repoClass.getSimpleName();
                    case "hashCode" -> System.identityHashCode(proxy);
                    case "equals" -> proxy == args[0];
                    default -> extra != null ? extra.apply(method, args) : null;
                });
    }

    private Long assegnaId(Object entity, AtomicLong seq) {
        try {
            Field f = Entita.class.getDeclaredField("id");
            f.setAccessible(true);
            Long id = (Long) f.get(entity);
            if (id == null) {
                id = seq.getAndIncrement();
                f.set(entity, id);
            }
            return id;
        } catch (Exception e) {
            return seq.getAndIncrement();
        }
    }
}