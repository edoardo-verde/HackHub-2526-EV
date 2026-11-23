package it.unicam.hackhub.service;

import it.unicam.hackhub.builder.HackathonBuilder;
import it.unicam.hackhub.dto.NuovoHackathonDto;
import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.UtenteRepository;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public class HackathonService implements IHackathonService{
    private HackatonRepository hackathons;
    private UtenteRepository utenti;

    public HackathonService(HackatonRepository hackathons, UtenteRepository utenti){
        this.hackathons = Objects.requireNonNull(hackathons);
        this.utenti = Objects.requireNonNull(utenti);
    }

    @Override
    public Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore) throws Exception {
        Hackathon hackathon = costruisci(hackathonDto, organizzatore);
        hackathons.addElement(hackathon);
        return hackathon;
    }

    @Override
    public void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore) throws Exception {
        hackathons.getById(idHackathon).verificaOrganizzatore(richiedente);
        getHackathon(idHackathon).aggiungiMentore(trovaUtente(usernameMentore));
    }

    @Override
    public void proclamaVincitore(long idHackathon, Utente richiedente, long idTeam) {

    }

    @Override
    public void iscriviTeam(long idHackathon, Team team, Utente richiedente) throws Exception {
        hackathons.getById(idHackathon).verificaOrganizzatore(richiedente);
        hackathons.getById(idHackathon).iscriviTeam(team);
    }

    @Override
    public Set<Hackathon> elencaTutti() {
        return hackathons.getAll();
    }

    @Override
    public Set<Hackathon> elencaPerStato(StatoHackathon statoHackathon) {
        return hackathons.getHackathonbyStato(statoHackathon);
    }

    @Override
    public Hackathon getHackathon(Long id) throws Exception {
        return hackathons.getById(id);
    }

    @Override
    public Hackathon getHackathonDelTeam(Team team) {
        return team.getHackatonInCorso();
    }

    @Override
    public Set<Hackathon> getHackathonDoveStaff(Utente utente) {
        return hackathons.getHackathonByStaff(utente);
    }

    private Utente trovaUtente(String username) throws Exception {
        return utenti.getUtenteByUsername(username)
                .orElseThrow(() -> new Exception("Utente inesistente: " + username));
    }

    private Hackathon costruisci(NuovoHackathonDto dto, Utente organizzatore) throws Exception {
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
