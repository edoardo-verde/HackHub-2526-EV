package it.unicam.hackhub.service;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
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

/**
 * Servizio applicativo responsabile della gestione del ciclo di vita e delle operazioni
 * principali sugli {@link Hackathon}, tra cui creazione, gestione dello staff,
 * iscrizione dei team, consultazione e proclamazione del team vincitore.
 */
@Service
@Transactional
public class HackathonService{
    private final HackathonRepository hackathons;
    private final UtenteRepository utenti;
    private final TeamRepository teams;
    private final Clock clock;
    private final PagamentoService pagamentoService;

    /**
     * Costruisce una nuova istanza di {@code HackathonService} inizializzando le dipendenze necessarie.
     *
     * @param hackathons       il repository per la persistenza degli hackathon (non può essere {@code null})
     * @param utenti           il repository per il recupero degli utenti (non può essere {@code null})
     * @param teams            il repository per il recupero dei team (non può essere {@code null})
     * @param clock            l'orologio di sistema utilizzato per ottenere la data corrente (non può essere {@code null})
     * @param pagamentoService il servizio incaricato dell'erogazione del premio in denaro (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public HackathonService(HackathonRepository hackathons, UtenteRepository utenti, TeamRepository teams, Clock clock,
                            PagamentoService pagamentoService){
        this.hackathons = Objects.requireNonNull(hackathons);
        this.utenti = Objects.requireNonNull(utenti);
        this.teams = Objects.requireNonNull(teams);
        this.clock = Objects.requireNonNull(clock);
        this.pagamentoService = Objects.requireNonNull(pagamentoService);
    }

    /**
     * Crea e salva un nuovo hackathon a partire dai dati forniti nel DTO,
     * assegnando l'utente richiedente come organizzatore.
     *
     * @param hackathonDto  il {@link NuovoHackathonDto} contenente i parametri dell'evento
     * @param organizzatore l'{@link Utente} che crea e organizza l'hackathon
     * @return l'istanza di {@link Hackathon} creata e persistita
     * @throws NoSuchElementException   se il giudice o uno dei mentori specificati non esiste
     * @throws IllegalArgumentException se i parametri violano i vincoli di validazione di {@link HackathonBuilder}
     */
    public Hackathon creaHackathon(NuovoHackathonDto hackathonDto, Utente organizzatore) {
        Hackathon hackathon = costruisci(hackathonDto, organizzatore);
        hackathons.save(hackathon);
        return hackathon;
    }

    /**
     * Aggiunge un mentore allo staff di un hackathon esistente.
     *
     * @param idHackathon     l'identificativo univoco dell'hackathon
     * @param richiedente     l'{@link Utente} che richiede l'operazione (deve essere l'organizzatore)
     * @param usernameMentore lo username dell'utente da aggiungere come mentore
     * @throws NoSuchElementException se l'hackathon o l'utente indicato come mentore non esiste
     * @throws AccessoNegatoException se il richiedente non è l'organizzatore dell'hackathon
     */
    public void aggiungiMentore(long idHackathon, Utente richiedente, String usernameMentore) {
        getHackathon(idHackathon).aggiungiMentore(trovaUtente(usernameMentore), richiedente);
    }

    /**
     * Proclama il team vincitore di un hackathon e avvia l'erogazione del premio in denaro.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param richiedente l'{@link Utente} che esegue la proclamazione (deve essere l'organizzatore)
     * @param idTeam      l'identificativo univoco del team designato come vincitore
     * @return l'istanza di {@link Pagamento} generata per l'accredito del premio
     * @throws NoSuchElementException   se l'hackathon o il team non esiste
     * @throws AccessoNegatoException   se il richiedente non è l'organizzatore
     * @throws IllegalArgumentException se il team non partecipa all'hackathon
     * @throws IllegalStateException    se lo stato dell'hackathon non consente la proclamazione
     */
    public Pagamento proclamaVincitore(long idHackathon, Utente richiedente, long idTeam) {
        Hackathon h = getHackathon(idHackathon);
        h.proclamaTeamVincitore(teams.trova(idTeam), richiedente);
        return pagamentoService.erogaPremio(h);
    }

    /**
     * Iscrive il team dell'utente richiedente all'hackathon specificato utilizzando la data odierna.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param richiedente l'{@link Utente} membro del team da iscrivere
     * @throws NoSuchElementException se l'hackathon non esiste
     * @throws IllegalStateException  se l'utente non appartiene ad alcun team, se le iscrizioni sono chiuse,
     *                                o se il team non rispetta i requisiti di iscrizione
     */
    public void iscriviTeam(long idHackathon, Utente richiedente) {
        getHackathon(idHackathon).iscriviTeam(richiedente.getTeam(), LocalDate.now(clock));
    }

    /**
     * Restituisce tutti gli hackathon che si trovano nello stato indicato.
     *
     * @param statoHackathon lo {@link StatoHackathon} su cui filtrare gli eventi
     * @return la lista degli {@link Hackathon} nello stato richiesto
     */
    @Transactional(readOnly = true)
    public List<Hackathon> elencaPerStato(StatoHackathon statoHackathon) {
        return hackathons.findByStato(statoHackathon);
    }

    /**
     * Restituisce l'elenco completo di tutti gli hackathon registrati nel sistema.
     *
     * @return la lista di tutti gli {@link Hackathon}
     */
    @Transactional(readOnly = true)
    public List<Hackathon> elencaTutti(){
        return hackathons.findAll();
    }

    private Utente trovaUtente(String username) {
        return utenti.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("Utente non trovato."));
    }

    /**
     * Recupera un hackathon tramite il suo identificativo univoco.
     *
     * @param id l'identificativo univoco dell'hackathon
     * @return l'istanza di {@link Hackathon} corrispondente
     * @throws NoSuchElementException se non esiste alcun hackathon con l'ID specificato
     */
    @Transactional(readOnly = true)
    public Hackathon getHackathon(Long id) {
        return hackathons.trova(id);
    }

    /**
     * Restituisce tutti gli hackathon in cui l'utente ricopre un ruolo nello staff
     * (organizzatore, giudice o mentore).
     *
     * @param utente l'{@link Utente} di cui cercare gli hackathon gestiti
     * @return la lista degli {@link Hackathon} associati allo staff dell'utente
     */
    @Transactional(readOnly = true)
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
                .setOrganizzatore(organizzatore)
                .setRegolamento(dto.regolamento());

        for(String username : dto.usernameMentori()){
            builder.addMentore(trovaUtente(username));
        }

        return builder.build();
    }
}
