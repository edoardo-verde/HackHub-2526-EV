package it.unicam.hackhub.service;

import it.unicam.hackhub.model.hackathon.HackathonBuilder;
import it.unicam.hackhub.dto.request.NuovoHackathonDto;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.TeamRepository;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
@Transactional
public class HackathonService{
    private final HackathonRepository hackathons;
    private final UtenteRepository utenti;
    private final TeamRepository teams;
    private final Clock clock;
    private final PagamentoService pagamentoService;

    public HackathonService(HackathonRepository hackathons, UtenteRepository utenti, TeamRepository teams, Clock clock,
                            PagamentoService pagamentoService){
        this.hackathons = Objects.requireNonNull(hackathons);
        this.utenti = Objects.requireNonNull(utenti);
        this.teams = Objects.requireNonNull(teams);
        this.clock = Objects.requireNonNull(clock);
        this.pagamentoService = Objects.requireNonNull(pagamentoService);
    }

    public Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore) {
        Hackathon hackathon = costruisci(hackathonDto, organizzatore);
        hackathons.save(hackathon);
        return hackathon;
    }

    public void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore) {
        getHackathon(idHackathon).aggiungiMentore(trovaUtente(usernameMentore), richiedente);
    }

    public Pagamento proclamaVincitore(long idHackathon, Utente richiedente, long idTeam) {
        Hackathon h = getHackathon(idHackathon);
        h.proclamaTeamVincitore(teams.trova(idTeam), richiedente);
        return pagamentoService.erogaPremio(h);
    }

    public void iscriviTeam(long idHackathon, Utente richiedente) {
        getHackathon(idHackathon).iscriviTeam(richiedente.getTeam(), LocalDate.now(clock));
    }

    @Transactional(readOnly = true)
    public List<Hackathon> elencaPerStato(StatoHackathon statoHackathon) {
        return hackathons.findByStato(statoHackathon);
    }

    @Transactional(readOnly = true)
    public List<Hackathon> elencaTutti(){
        return hackathons.findAll();
    }

    private Utente trovaUtente(String username) {
        return utenti.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("Utente non trovato."));
    }

    @Transactional(readOnly = true)
    public Hackathon getHackathon(Long id) {
        return hackathons.trova(id);
    }

    public List<Hackathon> getHackathonDoveStaff(Utente utente){
        return hackathons.findByStaff(utente);
    }

    private Hackathon costruisci(NuovoHackathonDto dto, Utente organizzatore) {
        HackathonBuilder builder = new HackathonBuilder();
        builder.setNome(dto.nome())
                .setLuogo(dto.luogo())
                .setInizioIscrizioni(dto.inizioIscrizioni())
                .setScadenzaIscrizioni(dto.scadenzaIscrizioni())
                .setDataInizio(dto.dataInizio())
                .setDataFine(dto.dataFine())
                .setPremioInDenaro(dto.premioInDenaro())
                .setDimensioneMaxTeam(dto.dimensioneMaxTeam())
                .setGiudice(trovaUtente(dto.usernameGiudice()))
                .setOrganizzatore(organizzatore);

        for(String username : dto.usernameMentori()){
            builder.addMentore(trovaUtente(username));
        }

        return builder.build();
    }
}
