package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.request.NuovaValutazioneDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.Valutazione;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.HackathonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/**
 * Servizio applicativo responsabile della gestione delle {@link Sottomissione}
 * nell'ambito di un {@link Hackathon}.
 * Consente ai team partecipanti di inviare o aggiornare i propri elaborati,
 * ai giudici di valutarli e allo staff di consultarne l'elenco completo.
 */
@Service
@Transactional
public class SottomissioneService {
    private final HackathonRepository hackathonRepository;

    /**
     * Costruisce una nuova istanza di {@code SottomissioneService} inizializzando il repository necessario.
     *
     * @param hackathonRepository il repository per l'accesso agli hackathon (non può essere {@code null})
     * @throws NullPointerException se {@code hackathonRepository} è {@code null}
     */
    public SottomissioneService(HackathonRepository hackathonRepository) {
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
    }

    /**
     * Registra una nuova sottomissione per il team dell'utente richiedente nell'hackathon specificato.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param membro      l'{@link Utente} componente del team che effettua l'invio
     * @param dto         il {@link NuovaSottomissioneDto} contenente nome e link del progetto
     * @return l'istanza di {@link Sottomissione} creata e registrata
     * @throws NoSuchElementException se l'hackathon non esiste
     * @throws AccessoNegatoException se l'utente non appartiene a un team iscritto all'hackathon
     * @throws IllegalStateException  se l'utente non ha un team, se lo stato dell'hackathon non permette invii
     *                                o se il team ha già inviato una sottomissione
     */
    public Sottomissione invia(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        return hackathonRepository.trova(idHackathon)
                .inviaSottomissione(membro, new Sottomissione(dto.nome(), membro.getTeam(), dto.link()));
    }

    /**
     * Aggiorna i dati (nome e link) della sottomissione già inviata dal team dell'utente.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param membro      l'{@link Utente} componente del team che richiede l'aggiornamento
     * @param dto         il {@link NuovaSottomissioneDto} con i nuovi dati del progetto
     * @throws NoSuchElementException se l'hackathon non esiste o se il team non ha ancora inviato una sottomissione
     * @throws AccessoNegatoException se l'utente non appartiene al team autore della sottomissione
     * @throws IllegalStateException  se lo stato dell'hackathon non consente modifiche alle sottomissioni
     */
    public void aggiorna(Long idHackathon, Utente membro, NuovaSottomissioneDto dto){
        hackathonRepository.trova(idHackathon).aggiornaSottomissione(membro, dto.nome(), dto.link());
    }

    /**
     * Assegna una {@link Valutazione} a una sottomissione da parte del giudice dell'hackathon.
     *
     * @param idHackathon     l'identificativo univoco dell'hackathon
     * @param idSottomissione l'identificativo univoco della sottomissione da valutare
     * @param giudice         l'{@link Utente} giudice che esprime la valutazione
     * @param valutazioneDto  il {@link NuovaValutazioneDto} contenente giudizio testuale e voto
     * @throws NoSuchElementException   se l'hackathon o la sottomissione non esiste
     * @throws AccessoNegatoException   se l'utente non è il giudice dell'hackathon
     * @throws IllegalArgumentException se il voto non è compreso tra 0 e 10
     * @throws IllegalStateException    se lo stato dell'hackathon non consente la valutazione
     */
    public void valuta(Long idHackathon, Long idSottomissione, Utente giudice, NuovaValutazioneDto valutazioneDto){
        hackathonRepository.trova(idHackathon).valutaSottomissione(giudice, idSottomissione,
                new Valutazione(valutazioneDto.giudizio(), valutazioneDto.voto()));
    }

    /**
     * Restituisce l'insieme di tutte le sottomissioni ricevute per un determinato hackathon,
     * previa verifica che l'utente appartenga allo staff dell'evento.
     *
     * @param idHackathon l'identificativo univoco dell'hackathon
     * @param staff       l'{@link Utente} dello staff (organizzatore, giudice o mentore) che richiede l'elenco
     * @return l'insieme non modificabile delle {@link Sottomissione} dell'hackathon
     * @throws NoSuchElementException se l'hackathon non esiste
     * @throws AccessoNegatoException se l'utente non fa parte dello staff dell'hackathon
     */
    @Transactional(readOnly = true)
    public Set<Sottomissione> getSottomissioni(Long idHackathon, Utente staff){
        Hackathon h = hackathonRepository.trova(idHackathon);
        h.verificaStaff(staff);
        return h.getSottomissioni();
    }


}
