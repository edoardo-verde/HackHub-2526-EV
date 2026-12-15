package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaCallDto;
import it.unicam.hackhub.dto.request.NuovaRichiestaSupportoDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.integration.calendar.CalendarService;
import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import it.unicam.hackhub.model.Call;
import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.CallRepository;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.RichiestaSupportoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/**
 * Servizio applicativo responsabile della gestione del supporto ai team durante gli hackathon.
 * Coordina l'invio delle {@link RichiestaSupporto} da parte dei partecipanti,
 * la consultazione delle richieste da parte dei mentori e la pianificazione delle
 * {@link Call} tramite l'integrazione con {@link CalendarService}.
 */
@Service
@Transactional
public class SupportoService {
    private final RichiestaSupportoRepository richieste;
    private final CallRepository calls;
    private final HackathonRepository hackathons;
    private final CalendarService calendar;

    /**
     * Costruisce una nuova istanza di {@code SupportoService} inizializzando le dipendenze necessarie.
     *
     * @param richieste  il repository per la persistenza delle richieste di supporto (non può essere {@code null})
     * @param calls      il repository per la persistenza delle call programmate (non può essere {@code null})
     * @param hackathons il repository per il recupero degli hackathon (non può essere {@code null})
     * @param calendar   il servizio di calendario per la prenotazione degli slot orari (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public SupportoService(RichiestaSupportoRepository richieste, CallRepository calls, HackathonRepository hackathons,
                           CalendarService calendar){
        this.richieste = Objects.requireNonNull(richieste);
        this.calls = Objects.requireNonNull(calls);
        this.hackathons = Objects.requireNonNull(hackathons);
        this.calendar = Objects.requireNonNull(calendar);
    }

    /**
     * Crea e salva una nuova richiesta di supporto per conto del team a cui appartiene l'utente.
     *
     * @param membro l'{@link Utente} membro del team che invia la richiesta
     * @param dto    il {@link NuovaRichiestaSupportoDto} contenente la descrizione del problema
     * @return l'istanza di {@link RichiestaSupporto} creata e persistita
     * @throws IllegalArgumentException se la descrizione è {@code null} o vuota
     * @throws AccessoNegatoException   se il team dell'utente non è iscritto all'hackathon
     * @throws IllegalStateException    se l'utente non ha un team, non partecipa ad alcun hackathon,
     *                                  o se lo stato dell'evento non consente richieste di supporto
     */
    public RichiestaSupporto richiediSupporto(Utente membro, NuovaRichiestaSupportoDto dto) {
        RichiestaSupporto r = new RichiestaSupporto(membro, dto.descrizione());
        richieste.save(r);
        return r;
    }

    /**
     * Restituisce tutte le richieste di supporto associate a uno specifico hackathon,
     * previa verifica che l'utente richiedente sia un mentore dell'evento.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param mentore     l'{@link Utente} mentore che richiede l'elenco
     * @return l'insieme delle {@link RichiestaSupporto} registrate per l'hackathon
     * @throws NoSuchElementException se l'hackathon non esiste
     * @throws AccessoNegatoException se l'utente non è assegnato come mentore all'hackathon
     */
    @Transactional(readOnly = true)
    public Set<RichiestaSupporto> getRichieste(Long idHackathon, Utente mentore) {
        Hackathon h = hackathons.trova(idHackathon);
        h.verificaMentore(mentore);
        return richieste.findByHackathon(h);
    }

    /**
     * Prenota uno slot sul calendario esterno e registra una nuova {@link Call} di supporto
     * in risposta a una richiesta aperta.
     *
     * @param idRichiesta l'identificativo univoco della richiesta di supporto da gestire
     * @param mentore     l'{@link Utente} mentore che prende in carico la richiesta
     * @param dto         il {@link NuovaCallDto} contenente data/ora di inizio e durata in minuti
     * @return l'istanza di {@link Call} creata e persistita
     * @throws NoSuchElementException se la richiesta di supporto non esiste
     * @throws AccessoNegatoException se l'utente non è un mentore dell'hackathon associato
     * @throws IllegalStateException  se la richiesta è già stata gestita o lo slot sul calendario è occupato
     */
    public Call proponiCall(Long idRichiesta, Utente mentore, NuovaCallDto dto) {
        RichiestaSupporto r = richieste.trova(idRichiesta);
        r.verificaGestibileDa(mentore);
        PrenotazioneCalendar p = calendar.prenota(
                mentore, r.getTeam(), dto.inizio(), Duration.ofMinutes(dto.durataMinuti()));
        Call call = r.registraCall(mentore, p);
        calls.save(call);
        return call;
    }


}
