package it.unicam.hackhub.service;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.InvitoRepository;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Servizio applicativo responsabile della gestione degli {@link Invito} tra utenti,
 * consentendo l'invio di nuove proposte di partecipazione a un team, la consultazione
 * degli inviti ricevuti e la loro accettazione o rifiuto.
 */
@Service
@Transactional
public class InvitoService{
    private final InvitoRepository invitoRepository;
    private final UtenteRepository utenteRepository;

    /**
     * Costruisce una nuova istanza di {@code InvitoService} inizializzando i repository necessari.
     *
     * @param invitoRepository il repository per la persistenza degli inviti (non può essere {@code null})
     * @param utenteRepository il repository per la ricerca degli utenti (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public InvitoService(InvitoRepository invitoRepository, UtenteRepository utenteRepository) {
        this.invitoRepository = Objects.requireNonNull(invitoRepository);
        this.utenteRepository = Objects.requireNonNull(utenteRepository);
    }

    /**
     * Crea e salva un nuovo invito destinato all'utente identificato dallo username indicato,
     * per unirsi al team del mittente.
     *
     * @param usernameInvitato lo username dell'utente destinatario dell'invito
     * @param mittente         l'{@link Utente} che invia l'invito (deve appartenere a un team)
     * @return l'istanza di {@link Invito} creata e persistita
     * @throws NoSuchElementException se non esiste alcun utente con lo username specificato
     * @throws IllegalStateException  se il mittente non appartiene ad alcun team
     */
    public Invito invita(String usernameInvitato, Utente mittente){
        Invito invito = new Invito(mittente, utenteRepository.findByUsername(usernameInvitato)
                .orElseThrow(() -> new NoSuchElementException("Utente non trovato.")));
        invitoRepository.save(invito);
        return invito;
    }

    /**
     * Accetta un invito pendente aggiungendo il destinatario al team corrispondente.
     *
     * @param idInvito    l'identificativo univoco dell'invito da accettare
     * @param richiedente l'{@link Utente} che accetta l'invito (deve coincidere con il destinatario)
     * @throws NoSuchElementException se l'invito non esiste
     * @throws AccessoNegatoException se il richiedente non è il destinatario dell'invito
     * @throws IllegalStateException  se l'invito è già stato gestito o se l'utente fa già parte di un team
     */
    public void accettaInvito(Long idInvito, Utente richiedente) {
        invitoRepository.trova(idInvito).accettaInvito(richiedente);
    }

    /**
     * Rifiuta un invito pendente contrassegnandolo come rifiutato.
     *
     * @param idInvito    l'identificativo univoco dell'invito da rifiutare
     * @param richiedente l'{@link Utente} che rifiuta l'invito (deve coincidere con il destinatario)
     * @throws NoSuchElementException se l'invito non esiste
     * @throws AccessoNegatoException se il richiedente non è il destinatario dell'invito
     * @throws IllegalStateException  se l'invito è già stato gestito
     */
    public void rifiutaInvito(Long idInvito, Utente richiedente) {
        invitoRepository.trova(idInvito).rifiutaInvito(richiedente);
    }

    /**
     * Restituisce l'elenco di tutti gli inviti attualmente in stato {@link StatoInvito#PENDENTE}
     * ricevuti dall'utente specificato.
     *
     * @param richiedente l'{@link Utente} di cui recuperare gli inviti pendenti
     * @return la lista degli {@link Invito} in attesa di risposta
     */
    @Transactional(readOnly = true)
    public List<Invito> getInvitiRicevuti(Utente richiedente){
        return invitoRepository.findByInvitatoAndStato(richiedente, StatoInvito.PENDENTE);
    }
}
