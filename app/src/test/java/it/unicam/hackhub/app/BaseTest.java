package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import org.junit.Before;

import java.util.Set;

public abstract class BaseTest {

    protected Team team;
    protected Set<Utente> utenti;
    protected UtenteRepository utenteRepository;

    @Before public void setUp() {
        utenti = listaUtenti();
        team = creaTeam();
        utenteRepository = new UtenteRepository(utenti);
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
        return new Team("TeamEsempio", utenti);
    }
}
