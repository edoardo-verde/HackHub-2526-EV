package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.NuovoTeamDto;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.service.TeamService;
import org.junit.Before;
import org.junit.Test;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

import static org.junit.Assert.assertThrows;

public class TeamTest extends BaseTest {

    private TeamService teamService;
    private TeamRepository teamRepository;

    @Before public void setUpAttributi() {
        teamRepository = new TeamRepository() {
            @Override
            public List<Team> findAll(Sort sort) {
                return List.of();
            }

            @Override
            public Page<Team> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Team> S save(S entity) {
                return null;
            }

            @Override
            public <S extends Team> List<S> saveAll(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public Optional<Team> findById(Long aLong) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Long aLong) {
                return false;
            }

            @Override
            public List<Team> findAll() {
                return List.of();
            }

            @Override
            public List<Team> findAllById(Iterable<Long> longs) {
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
            public void delete(Team entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Long> longs) {

            }

            @Override
            public void deleteAll(Iterable<? extends Team> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Team> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Team> List<S> saveAllAndFlush(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public void deleteAllInBatch(Iterable<Team> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Long> longs) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Team getOne(Long aLong) {
                return null;
            }

            @Override
            public Team getById(Long aLong) {
                return null;
            }

            @Override
            public Team getReferenceById(Long aLong) {
                return null;
            }

            @Override
            public <S extends Team> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Team> List<S> findAll(Example<S> example) {
                return List.of();
            }

            @Override
            public <S extends Team> List<S> findAll(Example<S> example, Sort sort) {
                return List.of();
            }

            @Override
            public <S extends Team> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Team> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Team> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Team, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }

            @Override
            public Optional<Team> findByNome(String nome) {
                return Optional.empty();
            }

            @Override
            public Team trova(Long id) {
                return TeamRepository.super.trova(id);
            }
        };
        teamService = new TeamService(teamRepository);
    }

    //Team
    @Test public void testaIstanzaTeam() {
        new Team("TeamTest2", getUtenteDalSet(0));
        new Team("TeamTest3", getUtenteDalSet(1));
    }

    @Test public void testaAggiuntaUtente() {
        for(int i=0; i<3; i++) {
            team.aggiungiUtente(getUtenteDalSet(i));
        }
    }

    @Test public void testaEliminazUtente() {
        team.aggiungiUtente(getUtenteDalSet(3));
        team.eliminaUtente(getUtenteDalSet(3));

        assertThrows(Exception.class, () -> {
            team.eliminaUtente(getUtenteDalSet(2));
        }).printStackTrace();
    }

    //TeamService
    @Test public void testaServizioCreazTeam() {
        teamService.creaTeam(new NuovoTeamDto("TeamTest4"),  getUtenteDalSet(2));

        assertThrows(Exception.class, () -> {
            teamService.creaTeam(new NuovoTeamDto("TeamTest5"),  getUtenteDalSet(2));
        }).printStackTrace();

    }

    @Test public void testaAbbandonoTeam() {
        teamService.creaTeam(new NuovoTeamDto("TeamTest6"),  getUtenteDalSet(2));
        teamService.abbandonaTeam(getUtenteDalSet(0));

        assertThrows(Exception.class, () -> {
            teamService.abbandonaTeam(getUtenteDalSet(2));
        }).printStackTrace();

    }

    /*@Test public void testaCambioTeam() {
        //teamService.cambioTeam(getUtenteDalSet(1), new Team("TeamCambio"));
    }*/

    /*public Set<Utente> listaUtenti() {
        return Set.of(
            new Utente("Edoardo Gialli", "edogialli", "edogialli@edoardi.it", "password"),      //Utente 0
            new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),  //Utente 1
            new Utente(null, null, null, null),                                                 //Utente 2
            new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")     //Utente 3
        );
    }

    public Utente getUtenteDalSet(int n) {
        return utenti.stream().skip(n).findFirst().get();
    }*/

}

//assertThrows(Exception.class, () -> {}).printStackTrace();
