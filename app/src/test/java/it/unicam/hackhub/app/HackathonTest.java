package it.unicam.hackhub.app;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.hackathon.HackathonBuilder;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.service.HackathonService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.Set;

public class HackathonTest extends BaseTest {

    private Hackathon hackathon;
    private HackathonService hackathonService;
    private HackathonRepository hackathonRepository;
    private HackathonBuilder hackathonBuilder;

    @Before public void setUpAttributi() {
        hackathonBuilder = new HackathonBuilder()
                .setNome("PrimoHackathon")
                .setLuogo("Camerino (MC)")
                .setInizioIscrizioni(LocalDate.of(2026, 11, 1))
                .setScadenzaIscrizioni(LocalDate.of(2026, 11, 19))
                .setDataInizio(LocalDate.of(2026, 11, 20))
                .setDataFine(LocalDate.of(2026, 12, 1))
                .setPremioInDenaro(180)
                .setDimensioneMaxTeam(4)
                .setGiudice(new Utente("Francesco Giuliani", "FraGiuliDEV", "fra.giuliani@giudici.hackhub.it", "1tfbh!Nc6"))
                .setOrganizzatore(new Utente("Giuseppe Vinci", "GiusVinORG", "gius.vinci@eventi.hackhub.it", "2klo!N2a"));
        for(int i=0; i<3; i++)
                hackathonBuilder.addMentore(getMentoreDaLista(i));

    }

    @Test public void testaIscrizioneTeam() {
        hackathon.iscriviTeam(team/*, new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")*/);
        hackathon.iscriviTeam(new Team("TeamEsempio2", getUtenteDalSet(2))/*, new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")*/);

    }
    /** informazioni sul metodo */
    public Utente getMentoreDaLista(int i) {
        return Set.of(
                new Utente("Pietro Mentoni", "PieMento", "pie.mentoni@staff.hackhub.it", "password"),
                new Utente("Vittorio Mentana", "VitMenta", "vit.mentana@staff.hackhub.it", "ids2526"),
                new Utente("Alice Mengoni", "AliMengo", "ali.mengoni@staff.hackhub.it", "wordpass")
        ).stream().skip(i).findFirst().get();
    }

    /*public Team creaTeam() {
        return new Team("TeamEsempio", Set.of(
                new Utente("Riccardo Gialli", "ricgialli", "ricgialli@edoardi.it", "password"),
                new Utente("Leonardo Bianchi", "leobianchi", "leobianchi@leonardi.it", "ids2526"),
                new Utente("Gerardo Violi", "gervioli", "gervioli@gerardi.it", "wordpass"),
                new Utente("Bernardo Aranci", "beraranci", "beraranci@bernardi.it", "unicam26")
        ));
    }*/
}

/*hackathon = new Hackathon(
                "PrimoHackathon",
                "Camerino (MC)",
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 19),
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 12, 1),
                180.00,
                4,
                new Utente("Francesco Giuliani", "FraGiuliDEV", "fra.giuliani@giudici.hackhub.it", "1tfbh!Nc6"),
                new Utente("Giuseppe Vinci", "GiusVinORG", "gius.vinci@eventi.hackhub.it", "2klo!N2a"),
                Set.of(
                        new Utente("Pietro Mentoni", "PieMento", "pie.mentoni@staff.hackhub.it", "password"),
                        new Utente("Vittorio Mentana", "VitMenta", "vit.mentana@staff.hackhub.it", "ids2526"),
                        new Utente("Alice Mengoni", "AliMengo", "ali.mengoni@staff.hackhub.it", "wordpass")
                )
        );*/
