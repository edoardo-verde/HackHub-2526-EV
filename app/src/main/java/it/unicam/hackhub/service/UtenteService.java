package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovoUtenteDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Servizio applicativo responsabile della gestione degli {@link Utente} sulla piattaforma.
 * Gestisce la registrazione di nuovi account, la verifica delle credenziali in fase di accesso
 * e l'aggiornamento della password.
 */
@Service
@Transactional
public class UtenteService {
    private final UtenteRepository utenteRepository;

    /**
     * Costruisce una nuova istanza di {@code UtenteService} inizializzando il repository necessario.
     *
     * @param utenteRepository il repository per la persistenza e la ricerca degli utenti (non può essere {@code null})
     * @throws NullPointerException se {@code utenteRepository} è {@code null}
     */
    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = Objects.requireNonNull(utenteRepository);
    }

    /**
     * Registra un nuovo utente nel sistema verificando l'univocità di username e indirizzo email.
     *
     * @param nuovoUtente il {@link NuovoUtenteDto} contenente i dati anagrafici e le credenziali del nuovo utente
     * @return l'istanza di {@link Utente} creata e persistita
     * @throws IllegalStateException se lo username o l'email indicati risultano già associati a un altro account
     */
    public Utente registraUtente(NuovoUtenteDto nuovoUtente) {
        Utente utente = new Utente(nuovoUtente.nomeCognome(), nuovoUtente.username(), nuovoUtente.mail(),
                nuovoUtente.password());
        if(utenteRepository.findByEmail(utente.getEmail()).isPresent() ||
                utenteRepository.findByUsername(utente.getUsername()).isPresent())
            throw new OperazioneNonConsentitaException("Email o username non disponibile.");
        utenteRepository.save(utente);
        return utente;
    }

    /**
     * Aggiorna la password di un utente previa verifica della password attuale.
     *
     * @param utente     l'{@link Utente} di cui modificare la password
     * @param vecchiaPsw la password attualmente in uso
     * @param NuovaPsw   la nuova password da impostare
     * @throws IllegalArgumentException se la password attuale è errata, se la nuova è {@code null} o vuota,
     *                                  oppure se coincide con quella precedente
     */
    public void cambiaPassword(Utente utente, String vecchiaPsw, String NuovaPsw) {
        utente.cambiaPassword(vecchiaPsw, NuovaPsw);
    }

    /**
     * Autentica un utente verificando la corrispondenza tra username e password.
     *
     * @param username lo username dell'utente che tenta l'accesso
     * @param password la password fornita per l'autenticazione
     * @return l'istanza di {@link Utente} autenticata
     * @throws AccessoNegatoException se lo username non esiste o se la password non corrisponde
     */
    @Transactional(readOnly = true)
    public Utente login(String username, String password){
        Utente utente = utenteRepository.findByUsername(username)
                .orElseThrow(() -> new AccessoNegatoException("Credenziali non valide."));
        if (!utente.verificaPassword(password))
            throw new AccessoNegatoException("Credenziali non valide.");
        return utente;
    }
}

