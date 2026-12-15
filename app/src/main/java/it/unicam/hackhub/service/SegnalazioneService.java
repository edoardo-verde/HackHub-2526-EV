package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaSegnalazioneDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.SegnalazioneRepository;
import it.unicam.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/**
 * Servizio applicativo responsabile della gestione delle {@link Segnalazione}
 * effettuate dai mentori nei confronti dei team partecipanti a un hackathon.
 * Consente l'inoltro di nuove segnalazioni, la loro consultazione da parte
 * dell'organizzatore e l'approvazione o il respingimento delle stesse.
 */
@Service
@Transactional
public class SegnalazioneService {
    private final SegnalazioneRepository segnalazioneRepository;
    private final TeamRepository teamRepository;
    private final HackathonRepository hackathonRepository;

    /**
     * Costruisce una nuova istanza di {@code SegnalazioneService} inizializzando i repository necessari.
     *
     * @param segnalazioneRepository il repository per la persistenza delle segnalazioni (non può essere {@code null})
     * @param teamRepository         il repository per il recupero dei team (non può essere {@code null})
     * @param hackathonRepository    il repository per il recupero degli hackathon (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public SegnalazioneService(SegnalazioneRepository segnalazioneRepository, TeamRepository teamRepository,
                               HackathonRepository hackathonRepository){
        this.segnalazioneRepository = Objects.requireNonNull(segnalazioneRepository);
        this.teamRepository = Objects.requireNonNull(teamRepository);
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
    }

    /**
     * Crea e salva una nuova segnalazione a carico di un team da parte di un mentore.
     *
     * @param dto         il {@link NuovaSegnalazioneDto} contenente l'ID del team e la descrizione
     * @param richiedente l'{@link Utente} mentore che inoltra la segnalazione
     * @return l'istanza di {@link Segnalazione} creata e persistita
     * @throws NoSuchElementException se il team specificato non esiste
     * @throws AccessoNegatoException se il richiedente non è un mentore dell'hackathon del team
     * @throws IllegalStateException  se il team non sta partecipando ad alcun hackathon
     */
    public Segnalazione segnala(NuovaSegnalazioneDto dto, Utente richiedente){
        Segnalazione segnalazione = new Segnalazione(teamRepository.trova(dto.idTeam()), richiedente,
                dto.descrizione());
        segnalazioneRepository.save(segnalazione);
        return segnalazione;
    }

    /**
     * Accetta una segnalazione pendente, escludendo il team segnalato dall'hackathon.
     *
     * @param idSegnalazione l'identificativo univoco della segnalazione da accettare
     * @param richiedente    l'{@link Utente} che approva la segnalazione (deve essere l'organizzatore)
     * @throws NoSuchElementException se la segnalazione non esiste
     * @throws AccessoNegatoException se il richiedente non è l'organizzatore dell'hackathon
     * @throws IllegalStateException  se la segnalazione è già stata lavorata
     */
    public void accettaSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.trova(idSegnalazione).accetta(richiedente);
    }

    /**
     * Respinge una segnalazione pendente mantenendo il team segnalato in gara.
     *
     * @param idSegnalazione l'identificativo univoco della segnalazione da respingere
     * @param richiedente    l'{@link Utente} che respinge la segnalazione (deve essere l'organizzatore)
     * @throws NoSuchElementException se la segnalazione non esiste
     * @throws AccessoNegatoException se il richiedente non è l'organizzatore dell'hackathon
     * @throws IllegalStateException  se la segnalazione è già stata lavorata
     */
    public void respingiSegnalazione(Long idSegnalazione, Utente richiedente){
        segnalazioneRepository.trova(idSegnalazione).respingi(richiedente);
    }

    /**
     * Restituisce tutte le segnalazioni associate a un determinato hackathon,
     * previa verifica che l'utente richiedente sia l'organizzatore dell'evento.
     *
     * @param idHackathon   l'identificativo univoco dell'hackathon
     * @param organizzatore l'{@link Utente} organizzatore che richiede l'elenco
     * @return l'insieme delle {@link Segnalazione} registrate per l'hackathon
     * @throws NoSuchElementException se l'hackathon non esiste
     * @throws AccessoNegatoException se l'utente non coincide con l'organizzatore dell'hackathon
     */
    @Transactional(readOnly = true)
    public Set<Segnalazione> getSegnalazioni(Long idHackathon, Utente organizzatore) {
        Hackathon h = hackathonRepository.trova(idHackathon);
        h.verificaOrganizzatore(organizzatore);
        return segnalazioneRepository.findByHackathon(h);
    }

}

